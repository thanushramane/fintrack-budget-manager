import {randomUUID} from 'node:crypto';
import {jsonStore} from './store.js';
import {createBase,finish,text,date,choice,validated} from './common.js';
const cats=['Food','Housing','Transport','Shopping','Health','Utilities','Salary','Other'];
export function cents(value,allowZero=false){if(!Number.isSafeInteger(value)||value<(allowZero?0:1)||value>1000000000)throw Error('Invalid amount in cents');return value}
export function validate(data={}){
 return {description:text(data.description,100,true),type:choice(data.type,['INCOME','EXPENSE']),amountCents:cents(data.amountCents),category:choice(data.category,cats),date:date(data.date)};
}
export function createApp(file){
 const store=jsonStore(file,{transactions:[],budgets:{}});const app=createBase();
 app.get('/api/transactions',(req,res)=>res.json(store.read().transactions.sort((a,b)=>b.date.localeCompare(a.date))));
 app.post('/api/transactions',validated((req,res)=>{const row={...validate(req.body),id:randomUUID()};store.change(s=>s.transactions.push(row));res.status(201).json(row)}));
 app.put('/api/transactions/:id',validated((req,res)=>{const row={...validate(req.body),id:req.params.id};if(!store.read().transactions.some(r=>r.id===row.id))return res.status(404).json({error:'Not found'});store.change(s=>{s.transactions=s.transactions.map(r=>r.id===row.id?row:r)});res.json(row)}));
 app.delete('/api/transactions/:id',(req,res)=>{if(!store.read().transactions.some(r=>r.id===req.params.id))return res.status(404).json({error:'Not found'});store.change(s=>{s.transactions=s.transactions.filter(r=>r.id!==req.params.id)});res.sendStatus(204)});
 const month=m=>date(m+'-01').slice(0,7);
 app.get('/api/budgets/:month',validated((req,res)=>res.json({amountCents:store.read().budgets[month(req.params.month)]||0})));
 app.put('/api/budgets/:month',validated((req,res)=>{const m=month(req.params.month),amountCents=cents(req.body.amountCents,true);store.change(s=>{s.budgets[m]=amountCents});res.json({amountCents})}));
 return finish(app);
}
