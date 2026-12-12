const $=(q,p=document)=>p.querySelector(q);
const $$=(q,p=document)=>[...p.querySelectorAll(q)];

function themeInit(){
 const saved=localStorage.getItem("theme")||"dark";
 document.documentElement.dataset.theme=saved;
 $$(".theme").forEach(b=>b.textContent=saved==="dark"?"Світла":"Темна");
}
function bindTheme(){
 $$(".theme").forEach(b=>b.onclick=()=>{
  const next=document.documentElement.dataset.theme==="dark"?"light":"dark";
  document.documentElement.dataset.theme=next;localStorage.setItem("theme",next);b.textContent=next==="dark"?"Світла":"Темна";
 });
}
function bindTabs(){
 $$(".tab").forEach(tab=>tab.onclick=()=>{
  $$(".tab").forEach(t=>t.classList.remove("active"));tab.classList.add("active");
  $$(".tab-panel").forEach(p=>p.classList.remove("active"));$("#"+tab.dataset.panel)?.classList.add("active");
 });
}
async function api(path, body={}){
 const r=await fetch(path,{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(body)});
 const data=await r.json();
 if(!r.ok) throw new Error(data.error||"Помилка запиту");
 return data;
}
function print(message, error=false){
 const c=$("#console"); if(!c)return;
 c.textContent+=(error?"Помилка: ":"")+message+"\n";
 c.scrollTop=c.scrollHeight;
}
async function loadSource(path){
 const r=await fetch("/api/source?path="+encodeURIComponent(path));
 const text=await r.text();
 if(!r.ok) throw new Error(text);
 const pre=$("#sourceCode"); if(pre) pre.textContent=text;
 const line=$("#sourceLines"); if(line) line.textContent=text.split("\n").map((_,i)=>i+1).join("\n");
}
function copySource(){
 navigator.clipboard.writeText($("#sourceCode").textContent).then(()=>print("Код скопійовано."));
}
function downloadSource(path){
 location.href="/api/download-source?path="+encodeURIComponent(path);
}

themeInit(); document.addEventListener("DOMContentLoaded",()=>{bindTheme();bindTabs();initLab();});

const labInfo={
1:{title:"ЛР1. Основи Java",goal:"Ознайомитися з основами Java та реалізувати обчислення формули варіанта №2.",task:"Варіант №2: L=cot(c)^2+(2*x^3+5)/sqrt(c+7). Котангенс = cos(c)/sin(c), кути в радіанах, c=1.0, x вводиться Scanner.",paths:["src/main/java/ua/nubip/kn24003p/lab1/Lab1.java"]},
2:{title:"ЛР2. Розгалуження",goal:"Реалізувати перевірку ОДЗ: c>-7, sin(c) не дорівнює нулю, аргументи скінченні.",task:"Ввести x і c, врахувати числову похибку допуском 1e-12 і використовувати if-else; недопустимі дані не обчислювати.",paths:["src/main/java/ua/nubip/kn24003p/lab2/Lab2.java"]},
3:{title:"ЛР3. Виключні ситуації",goal:"Навчитися обробляти виключення та гарантувати завершення програми.",task:"Обробити буквене і порожнє введення, NaN, Infinity, некоректні числа та порушення ОДЗ конструкціями try/catch/finally/throw.",paths:["src/main/java/ua/nubip/kn24003p/lab3/Lab3.java"]},
4:{title:"ЛР4. Цикли",goal:"Порівняти реалізації табулювання виразу через for і while.",task:"Проміжок [-15; 7.4], крок 0.6, не більше 38 ітерацій. Обчислювати x через номер ітерації і включати точки до 7.2.",paths:["src/main/java/ua/nubip/kn24003p/lab4/Lab4For.java","src/main/java/ua/nubip/kn24003p/lab4/Lab4While.java"]},
5:{title:"ЛР5. Класи та об'єкти",goal:"Створити клас-модель Expression і продемонструвати інкапсуляцію.",task:"Приватні x/c, конструктори, getters/setters, static і instance calculate, перевірка ОДЗ і лічильник об'єктів.",paths:["src/main/java/ua/nubip/kn24003p/lab5/model/Expression.java","src/main/java/ua/nubip/kn24003p/lab5/Lab5.java"]},
6:{title:"ЛР6. Агрегація та успадкування",goal:"Продемонструвати Vehicle, Engine і Car.",task:"Успадкування, агрегація Engine у Car, інкапсуляція, перевантаження, перевизначення і поліморфізм.",paths:["src/main/java/ua/nubip/kn24003p/lab6/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab6/Engine.java","src/main/java/ua/nubip/kn24003p/lab6/Car.java","src/main/java/ua/nubip/kn24003p/lab6/Lab6.java"]},
7:{title:"ЛР7. Абстракції та інтерфейси",goal:"Продемонструвати абстрактний Vehicle та дві ролі інтерфейсів.",task:"Car успадковує Vehicle і реалізує Drivable і Serviceable. Показати поліморфізм через три типи посилань.",paths:["src/main/java/ua/nubip/kn24003p/lab7/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab7/Engine.java","src/main/java/ua/nubip/kn24003p/lab7/Car.java","src/main/java/ua/nubip/kn24003p/lab7/Drivable.java","src/main/java/ua/nubip/kn24003p/lab7/Serviceable.java","src/main/java/ua/nubip/kn24003p/lab7/Lab7.java"]}
};

function initLab(){
 const n=document.body.dataset.lab;if(!n)return;
 const info=labInfo[n];$("#labTitle").textContent=info.title;
 $("#goal").textContent=info.goal;$("#task").textContent=info.task;
 $("#theory").innerHTML=n===1
 ? theory1():n===2?theory2():n===3?theory3():n===4?theory4():n===5?theory5():n===6?theory6():theory7();
 const select=$("#sourceSelect"); if(select){info.paths.forEach(p=>{const o=document.createElement("option");o.value=p;o.textContent=p.split("/").pop();select.append(o)});select.onchange=()=>loadSource(select.value);loadSource(select.value||info.paths[0]);}
 const view=$("#reportView");if(view)view.href="/api/report?name=Lab"+n+".md";
 setupActions(n);
}
function theory1(){return `<h3>Теорія</h3><p><b>Трансляція:</b> компіляція Java-коду у bytecode та інтерпретація або JIT-компіляція JVM. Компілятор перекладає .java у .class, JVM виконує bytecode.</p><p><b>Синтаксична помилка</b> порушує граматику (наприклад, пропущена <code>;</code>). <b>Семантична</b> — порушує зміст або типи (наприклад, присвоєння String змінній int).</p><p><b>Кросплатформність:</b> однаковий bytecode запускається JVM для конкретної ОС.</p><p><b>Ідентифікатор</b> — ім'я змінної/методу/класу; змінна має тип, ім'я і значення. Ініціалізація задає початкове значення.</p><p><b>Цілі типи:</b> byte, short, int, long. Розширення — byte→int виконуються автоматично; звуження — long→int потребує явного приведення.</p>`}
function theory2(){return `<h3>Теорія</h3><p>Логічні: <code>&amp;&amp;</code>, <code>||</code>, <code>!</code>, побітові <code>&amp;</code>, <code>|</code>, <code>^</code>, тернарний <code>?:</code>.</p><p>Імплікацію <code>A→B</code> замінюють виразом <code>!A || B</code>.</p><p>Кон'юнкція істинна, коли обидва true; XOR хибне, коли обидва однакові: обидва true або обидва false.</p><p>Повне розгалуження містить else для альтернативи, скорочене — лише if; break завершує блок switch/cycle, default виконується за відсутності збігу.</p>`}
function theory3(){return `<h3>Теорія</h3><p>try/catch відокремлюють нормальний алгоритм і відновлення після помилок; кілька catch відрізняють типи та реагують окремо. finally завжди завершує ресурси/очищення при нормальному чи винятковому виході. throw створює виняток явно.</p>`}
function theory4(){return `<h3>Теорія</h3><p>for зручно керує лічильником у заголовку; while перевіряє умову до кожної ітерації. Обчислення x=<code>-15+i*0.6</code> усуває накопичення похибки. continue пропускає поточний крок після перевірки ОДЗ.</p>`}
function theory5(){return `<h3>Теорія</h3><p>Клас — тип із атрибутами й методами; об'єкт — екземпляр. getters/setters забезпечують контроль доступу. Типізований метод повертає значення, void — ні. Конструктори ініціалізують об'єкт. Перевантаження вибирає метод за сигнатурою. static належить класу.</p><p>Пакети організують простір імен і модульність; клас відкривається як <code>package.subpackage.Type</code>.</p>`}
function theory6(){return `<h3>Теорія</h3><p>ООП: абстракція, інкапсуляція, успадкування, поліморфізм. Перевантаження має різні параметри, перевизначення замінює реалізацію @Override в нащадка.</p><p>Агрегація — посилання на незалежний об'єкт; композиція — життєвий цикл частини належить цілому. private приховує член у класі, protected відкриває пакету і нащадкам. super звертається до суперкласу, this — до поточного об'єкта.</p>`}
function theory7(){return `<h3>Теорія</h3><p>Абстрактний клас може містити реалізації й абстрактні методи та є моделлю спадкування. Інтерфейс описує контракт; у Java кратне успадкування типів реалізується кількома інтерфейсами.</p>`}

function setupActions(n){
 const run=$("#run");if(!run)return;
 run.onclick=async()=>{
  $("#console").textContent="";
  try{
   if(n==1||n==2||n==3||n==5){const x=$("#x").value,c=$("#c").value;const data=await api("/api/lab"+n,{x,c});print(JSON.stringify(data,null,2));}
   if(n==4){const c=$("#c").value;const data=await api("/api/lab4",{c});renderLab4(data);}
   if(n==6){const action=$("#lab6Action").value;const data=await api("/api/lab6/action",{action,value:$("#lab6Value").value,brand:$("#brand")?.value,year:$("#year")?.value,doors:$("#doors")?.value,engineType:$("#engineType")?.value,power:$("#power")?.value,volume:$("#volume")?.value});print(JSON.stringify(data,null,2));}
   if(n==7){const action=$("#lab7Action").value;const data=await api("/api/lab7/action",{action,value:$("#lab7Value").value,brand:$("#brand")?.value,year:$("#year")?.value,doors:$("#doors")?.value,engineType:$("#engineType")?.value,power:$("#power")?.value,volume:$("#volume")?.value});print(JSON.stringify(data,null,2));}
  }catch(e){print(e.message,true)}
 };
}
function renderLab4(data){
 print("38 ітерацій: "+data.iterations+", виконано="+data.executed+", пропущено="+data.skipped);
 const wrap=$("#lab4Table");let html="<table><thead><tr><th>№</th><th>x</th><th>c</th><th>L</th><th>Статус</th></tr></thead><tbody>";
 data.forRows.forEach(r=>{html+=`<tr><td>${r.iteration}</td><td>${r.x.toFixed(6)}</td><td>${r.c.toFixed(6)}</td><td>${Number.isFinite(r.result)?r.result.toFixed(6):"-"}</td><td>${r.status}</td></tr>`});html+="</tbody></table>";wrap.innerHTML=html;
 drawChart(data.forRows);
}
function drawChart(rows){
 const canvas=$("#chart");if(!canvas)return;const ctx=canvas.getContext("2d");canvas.width=900;canvas.height=320;ctx.clearRect(0,0,900,320);
 const valid=rows.filter(r=>Number.isFinite(r.result));if(!valid.length)return;
 const xs=valid.map(r=>r.x),ys=valid.map(r=>r.result),minX=Math.min(...xs),maxX=Math.max(...xs),minY=Math.min(...ys),maxY=Math.max(...ys);
 ctx.strokeStyle="#9b5de5";ctx.lineWidth=3;ctx.beginPath();
 valid.forEach((r,i)=>{const x=45+(r.x-minX)/(maxX-minX||1)*830;const y=280-(r.result-minY)/(maxY-minY||1)*240;i?ctx.lineTo(x,y):ctx.moveTo(x,y)});ctx.stroke();
}
