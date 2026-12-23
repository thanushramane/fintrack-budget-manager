import {test} from 'node:test';
import assert from 'node:assert/strict';
import {mkdtempSync,rmSync} from 'node:fs';
import {tmpdir} from 'node:os';
import path from 'node:path';
import {createApp,validate} from './app.js';
test('validates cents and dates',()=>{assert.throws(()=>validate({description:'x',type:'EXPENSE',category:'Food',date:'2026-02-31',amountCents:150}));assert.throws(()=>validate({description:'x',type:'EXPENSE',category:'Food',date:'2026-02-01',amountCents:-1}))});
test('transaction CRUD and monthly budgets survive restart',async()=>{
 const dir=mkdtempSync(path.join(tmpdir(),'fintrack-')),file=path.join(dir,'store.json');let server;
 async function start(){server=createApp(file).listen(0,'127.0.0.1');await new Promise(r=>server.once('listening',r));return 'http://127.0.0.1:'+server.address().port+'/api'}
 async function stop(){await new Promise(r=>server.close(r))}
 try{let url=await start();const send=(method,p,b)=>fetch(url+p,{method,headers:{'Content-Type':'application/json'},body:JSON.stringify(b)});
 const data={description:'Train ticket',type:'EXPENSE',category:'Transport',date:'2026-12-01',amountCents:2400};
 assert.equal((await send('POST','/transactions',{})).status,400);
 const added=await send('POST','/transactions',data);assert.equal(added.status,201);const row=await added.json();
 assert.equal((await(await send('GET','/transactions')).json()).length,1);
 assert.equal((await(await send('PUT','/transactions/'+row.id,{...data,amountCents:3500})).json()).amountCents,3500);
 assert.equal((await send('PUT','/budgets/2026-12',{amountCents:50000})).status,200);
 await stop();url=await start();
 assert.equal((await(await send('GET','/transactions')).json())[0].amountCents,3500);
 assert.equal((await(await send('GET','/budgets/2026-12')).json()).amountCents,50000);
 assert.equal((await send('DELETE','/transactions/'+row.id)).status,204);
 assert.equal((await send('DELETE','/transactions/'+row.id)).status,404);
 }finally{if(server?.listening)await stop();rmSync(dir,{recursive:true,force:true})}
});
