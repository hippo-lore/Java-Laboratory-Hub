const moduleLabData={
8:["src/main/java/ua/nubip/kn24003p/lab8/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab8/VehicleCollection.java","src/main/java/ua/nubip/kn24003p/lab8/Lab8.java"],
9:["src/main/java/ua/nubip/kn24003p/lab9/VehicleOperations.java","src/main/java/ua/nubip/kn24003p/lab9/Lab9.java"],
10:["src/main/java/ua/nubip/kn24003p/lab10/VehicleFileService.java","src/main/java/ua/nubip/kn24003p/lab10/Lab10.java"],
11:["src/main/java/ua/nubip/kn24003p/lab11/VehicleRepository.java","src/main/java/ua/nubip/kn24003p/lab11/VehicleService.java","src/main/java/ua/nubip/kn24003p/lab11/Lab11.java","src/main/java/ua/nubip/kn24003p/api/Module2Controller.java"]
};

function moduleApi(path,body,method="POST"){
 return fetch(path,{method,headers:body instanceof FormData?undefined:{"Content-Type":"application/json"},body:body instanceof FormData?body:JSON.stringify(body)})
 .then(async r=>{const data=r.headers.get("content-type")?.includes("json")?await r.json():await r.text();if(!r.ok)throw new Error(data.error||data||"Помилка запиту");return data;});
}
function modulePrint(text,elementId="console"){
 const c=document.getElementById(elementId);if(c)c.textContent+=(typeof text==="string"?text:JSON.stringify(text,null,2))+"\n";
}
function renderVehicles(vehicles,elementId="vehicleTable"){
 const table=document.getElementById(elementId);if(!table)return;
 table.innerHTML="<thead><tr><th>ID</th><th>Марка</th><th>Модель</th><th>Рік</th><th>Макс. швидкість</th></tr></thead><tbody>"+
 vehicles.map(v=>`<tr><td>${v.id??"-"}</td><td>${escapeHtml(String(v.brand??""))}</td><td>${escapeHtml(String(v.model??""))}</td><td>${v.productionYear??v.year??"-"}</td><td>${v.maxSpeed??"-"} км/год</td></tr>`).join("")+"</tbody>";
}
function escapeHtml(text){
 return text.replace(/&/g,"&amp;").replace(/</g,"&lt;").replace(/>/g,"&gt;");
}
function initModulePage(){
 const n=document.body.dataset.moduleLab;if(!n)return;
 const paths=moduleLabData[n];
 if(paths) initSourceFiles(paths);
 const report=document.getElementById("reportView");
 if(report) report.href="/api/report?name="+({8:"Lab8.md",9:"Lab9.md",10:"Lab10.md",11:"Lab11.md"}[n]||"Module2.md");
 setupModuleActions(n);
}
function setupModuleActions(n){
 if(n==="8"){
  document.getElementById("lab8Run")?.addEventListener("click",async()=>{
   const action=document.getElementById("lab8Action").value;
   const body={action,minimum:document.getElementById("lab8Minimum").value,
    index:document.getElementById("lab8Index").value,brand:document.getElementById("lab8Brand").value,
    model:document.getElementById("lab8Model").value,year:document.getElementById("lab8Year").value,
    speed:document.getElementById("lab8Speed").value};
   try{const data=await moduleApi("/api/module2/lab8/action",body);renderVehicles(data.vehicles);modulePrint(data.lines.join?data.lines.join("\n"):data);}
   catch(e){modulePrint(e.message)}
  });
 }else if(n==="9"){
  document.getElementById("lab9Run")?.addEventListener("click",async()=>{
   const action=document.getElementById("lab9Action").value;
   const body={action,text:document.getElementById("lab9Text").value,regex:document.getElementById("lab9Regex").value};
   try{const data=await moduleApi("/api/module2/lab9/action",body);renderVehicles(data.vehicles);modulePrint(data.minimum+"\n"+data.maximum);}
   catch(e){modulePrint(e.message)}
  });
 }else if(n==="10"){
  document.getElementById("lab10TextFile")?.addEventListener("change",async e=>{
   if(!e.target.files[0])return;
   const form=new FormData();form.append("file",e.target.files[0]);
   try{const data=await moduleApi("/api/module2/lab10/upload",form);renderVehicles(data.vehicles);modulePrint("З текстового файла зчитано "+data.count+" записів.");}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab10DatFile")?.addEventListener("change",async e=>{
   if(!e.target.files[0])return;
   const form=new FormData();form.append("file",e.target.files[0]);
   try{const data=await moduleApi("/api/module2/lab10/binary-upload",form);renderVehicles(data.vehicles);modulePrint("З бінарного файла прочитано "+data.count+" записів.");}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab10Upload")?.addEventListener("change",async e=>{
   if(!e.target.files[0])return;
   const form=new FormData();form.append("file",e.target.files[0]);
   try{const data=await moduleApi("/api/module2/lab10/upload",form);renderVehicles(data.vehicles);modulePrint("Зчитано "+data.count+" транспортних засобів.");}
   catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab10Example")?.addEventListener("click",async()=>{
   try{const data=await fetch("/api/module2/lab10/example").then(r=>r.json());renderVehicles(data.vehicles);modulePrint("Завантажено приклад: "+data.count+" записів.");}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab10Sort")?.addEventListener("click",async()=>{
   try{const data=await moduleApi("/api/module2/lab10/sort",{});renderVehicles(data.vehicles);modulePrint("Масив відсортовано за максимальною швидкістю.");}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab10Open")?.addEventListener("click",async()=>{
   try{const data=await moduleApi("/api/module2/lab10/open",{});renderVehicles(data.vehicles);modulePrint(data.text.join("\n"));}catch(e){modulePrint(e.message)}
  });
 }else if(n==="11"){
  async function load(){
   try{const vehicles=await fetch("/api/module2/lab11").then(r=>r.json());renderVehicles(vehicles);modulePrint("Базу даних завантажено.");}catch(e){modulePrint(e.message)}
  }
  document.getElementById("lab11Load")?.addEventListener("click",load);
  document.getElementById("lab11Create")?.addEventListener("click",async()=>{
   const body={brand:document.getElementById("dbBrand").value,model:document.getElementById("dbModel").value,productionYear:document.getElementById("dbYear").value,maxSpeed:document.getElementById("dbSpeed").value};
   try{await moduleApi("/api/module2/lab11",body);modulePrint("Запис успішно додано.");load();}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab11Update")?.addEventListener("click",async()=>{
   const id=document.getElementById("dbId").value;
   const body={brand:document.getElementById("dbBrand").value,model:document.getElementById("dbModel").value,productionYear:document.getElementById("dbYear").value,maxSpeed:document.getElementById("dbSpeed").value};
   try{await moduleApi("/api/module2/lab11/"+id,body,"PUT");modulePrint("Запис успішно оновлено.");load();}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab11Delete")?.addEventListener("click",async()=>{
   const id=document.getElementById("dbId").value;
   try{await moduleApi("/api/module2/lab11/"+id,{}, "DELETE");modulePrint("Запис успішно видалено.");load();}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab11Search")?.addEventListener("click",async()=>{
   const text=document.getElementById("dbSearch").value;
   try{const vehicles=await fetch("/api/module2/lab11/search?text="+encodeURIComponent(text)).then(r=>r.json());renderVehicles(vehicles);modulePrint("Знайдено: "+vehicles.length);}catch(e){modulePrint(e.message)}
  });
  document.getElementById("lab11Speed")?.addEventListener("click",async()=>{
   const speed=document.getElementById("dbMinimum").value;
   try{const vehicles=await fetch("/api/module2/lab11/min-speed?speed="+encodeURIComponent(speed)).then(r=>r.json());renderVehicles(vehicles);modulePrint("Відібрано записів: "+vehicles.length);}catch(e){modulePrint(e.message)}
  });
  load();
 }
}
document.addEventListener("DOMContentLoaded",initModulePage);
