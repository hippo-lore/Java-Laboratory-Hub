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
  document.documentElement.dataset.theme=next;
  localStorage.setItem("theme",next);
  $$(".theme").forEach(x=>x.textContent=next==="dark"?"Світла":"Темна");
 });
}
function bindTabs(){
 $$(".tab").forEach(tab=>tab.onclick=()=>{
  $$(".tab").forEach(t=>t.classList.remove("active"));
  tab.classList.add("active");
  $$(".tab-panel").forEach(p=>p.classList.remove("active"));
  $("#"+tab.dataset.panel)?.classList.add("active");
 });
}
async function api(path,body={}){
 const r=await fetch(path,{method:"POST",headers:{"Content-Type":"application/json"},body:JSON.stringify(body)});
 const data=await r.json();
 if(!r.ok) throw new Error(data.error||"Помилка запиту");
 return data;
}
function print(message,error=false){
 const c=$("#console"); if(!c)return;
 c.textContent+=(error?"Помилка: ":"")+message+"\n";
 c.scrollTop=c.scrollHeight;
}
function escapeHtml(text){
 return text.replace(/&/g,"&amp;").replace(/</g,"&lt;").replace(/>/g,"&gt;");
}
function highlightJava(text){
 const regex=/(\/\/.*$|\/\*[\s\S]*?\*\/|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|\b(?:abstract|boolean|break|byte|case|catch|char|class|continue|default|double|else|extends|final|finally|for|if|implements|import|int|interface|long|new|package|private|protected|public|record|return|static|super|this|throw|throws|try|void|while)\b|\b(?:true|false|null)\b|\b\d+(?:\.\d+(?:[eE][+-]?\d+)?)?\b)/gm;
 let out="",last=0;
 for(const match of text.matchAll(regex)){
  out+=escapeHtml(text.slice(last,match.index));
  const token=match[0];
  let cls="tok-number";
  if(token.startsWith("//")||token.startsWith("/*")) cls="tok-comment";
  else if(token.startsWith('"')||token.startsWith("'")) cls="tok-string";
  else if(/^(abstract|boolean|break|byte|case|catch|char|class|continue|default|double|else|extends|final|finally|for|if|implements|import|int|interface|long|new|package|private|protected|public|record|return|static|super|this|throw|throws|try|void|while)$/.test(token)) cls="tok-keyword";
  else if(/^(true|false|null)$/.test(token)) cls="tok-literal";
  out+=`<span class="${cls}">${escapeHtml(token)}</span>`;
  last=match.index+token.length;
 }
 return out+escapeHtml(text.slice(last));
}
async function loadSourceCard(path,container){
 const r=await fetch("/api/source?path="+encodeURIComponent(path));
 const text=await r.text();
 if(!r.ok) throw new Error(text);
 const card=document.createElement("article");
 card.className="source-card";
 const name=path.split("/").pop();
 card.innerHTML=`<header class="source-header"><div><h3>${name}</h3><code class="source-path">${path}</code></div><div class="source-actions"><button class="button secondary show-code" type="button">Показати код</button><button class="button secondary copy-code" type="button">Копіювати код</button><button class="button secondary download-code" type="button">Завантажити Java-файл</button></div></header><div class="source-body" hidden><div class="line-numbers" aria-hidden="true"></div><pre><code class="java-code"></code></pre></div>`;
 card.queryData={path,text};
 card.querySelector(".java-code").innerHTML=highlightJava(text);
 card.querySelector(".line-numbers").innerHTML=text.split("\n").map((_,i)=>`<span>${i+1}</span>`).join("");
 card.querySelector(".show-code").onclick=e=>{
  const body=card.querySelector(".source-body");body.hidden=!body.hidden;e.target.textContent=body.hidden?"Показати код":"Сховати код";
 };
 card.querySelector(".copy-code").onclick=async()=>{
  await navigator.clipboard.writeText(text);
  print(`Скопійовано повний код ${name}.`);
 };
 card.querySelector(".download-code").onclick=()=>location.href="/api/download-source?path="+encodeURIComponent(path);
 container.appendChild(card);
}
async function initSourceFiles(paths){
 const container=$("#sourceFiles");if(!container)return;
 container.textContent="";
 for(const path of paths){
  try{await loadSourceCard(path,container)}catch(e){print(e.message,true)}
 }
}
function downloadSource(path){location.href="/api/download-source?path="+encodeURIComponent(path);}

const labInfo={
1:{title:"ЛР1. Основи Java",
goal:"Ознайомитися з основами Java, її програмними конструкціями та реалізувати обчислення формули варіанта №2.",
task:"ЛР1. Формула варіанта №2: L=cot(c)^2+(2*x^3+5)/sqrt(c+7). Котангенс обчислюється як cos(c)/sin(c). Кути задаються в радіанах. Параметр c=1.0, параметр x вводиться з клавіатури через Scanner. У консоль потрібно вивести x, c і результат. Додати опис алгоритму, пояснення коду, приклади виконання та висновок.",
paths:["src/main/java/ua/nubip/kn24003p/lab1/Lab1.java"],explanation:"Клас Lab1 містить статичний метод calculate(double x,double c). У методі котангенс обчислюється часткою Math.cos(c)/Math.sin(c), а повне значення — сумою котангенса в квадраті й дробової частини. Метод main зчитує x через Scanner і передає c=1.0."},
2:{title:"ЛР2. Розгалуження",
goal:"Навчитися перевіряти область допустимих значень за допомогою повного і скороченого розгалуження.",
task:"Доповнити ЛР1 перевіркою ОДЗ: c>-7, sin(c) не дорівнює нулю, x і c є скінченними числами. Використати if-else. Врахувати числову похибку допуском 1e-12 для рівності sin(c) нулю. Дозволити вводити x і c. Для кожної помилки повідомляти конкретну причину і не виконувати обчислення.",
paths:["src/main/java/ua/nubip/kn24003p/lab2/Lab2.java"],explanation:"Метод validate перевіряє Double.isFinite, умову c>-7 та абсолютне значення sin(c) відносно допуску 1e-12. Метод calculate повторно перевіряє ОДЗ і кидає IllegalArgumentException при порушенні."},
3:{title:"ЛР3. Виняткові ситуації",
goal:"Реалізувати надійне введення та обробку виняткових ситуацій у Java.",
task:"Доповнити попередню програму try/catch/finally/throw. Реалізувати обробку букв замість чисел, порожнього введення, некоректних чисел, NaN, Infinity та порушення ОДЗ. Використати IllegalArgumentException, NumberFormatException і розглянути InputMismatchException. Програма не повинна аварійно завершуватись.",
paths:["src/main/java/ua/nubip/kn24003p/lab3/Lab3.java"],explanation:"calculate приймає рядкові значення, перевіряє порожнечу та використовує Double.parseDouble у try/catch. Double.isFinite відсіює NaN/Infinity, перевірки ОДЗ кидають IllegalArgumentException, а метод main демонструє catch і finally."},
4:{title:"ЛР4. Цикли",
goal:"Порівняти табулювання виразу двома способами — циклом for і while.",
task:"Обчислити вираз для x у проміжку [-15; 7.4] з кроком 0.6 для N=2. Початок -15, кінець 7.4, крок 0.6. Виконати незалежно цикли for і while. Обчислювати x через номер ітерації -15+i*0.6. Мати 38 ітерацій до x=7.2 включно, не додавати точку 7.4. При порушенні ОДЗ пропускати ітерацію через continue; у while явно змінювати лічильник.",
paths:["src/main/java/ua/nubip/kn24003p/lab4/Lab4For.java","src/main/java/ua/nubip/kn24003p/lab4/Lab4While.java"],explanation:"Lab4For має цикл від i=0 до 37, а Lab4While повторює ту саму операцію з явним i++. validate перевіряє ОДЗ, formula обчислює вираз. Сервер порівнює обидві таблиці за нумерацією і точним значенням x."},
5:{title:"ЛР5. Класи та об'єкти",
goal:"Створити предметний клас Expression і продемонструвати інкапсуляцію, конструктори та статичні елементи.",
task:"Створити пакет lab5 і підпакет lab5.model. Клас Expression має приватні x/c, конструктори без параметрів і з параметрами, get/set методи, нестатичний calculate(), статичний calculate(double x,double c), перевірку ОДЗ та винятки, а також static лічильник об'єктів. Головний Lab5 створює два об'єкти різними конструкторами.",
paths:["src/main/java/ua/nubip/kn24003p/lab5/model/Expression.java","src/main/java/ua/nubip/kn24003p/lab5/Lab5.java"],explanation:"Expression зберігає стан у приватних полях і контролює його setter-методами. calculate() перевантажено статичною версією з параметрами. Конструктор без параметрів делегує параметризованому через this(...)."},
6:{title:"ЛР6. Агрегація та успадкування",
goal:"Продемонструвати ООП-модель транспортного засобу: Vehicle, Engine, Car.",
task:"Створити пакет lab6 і класи Vehicle, Engine, Car. Vehicle — базовий клас; Engine — агрегований компонент; Car успадковує Vehicle і посилається на окремо створений Engine. Реалізувати конструктори без і з параметрами у кожному предметному класі, перевантаження і перевизначення, прискорення лише при запущеному двигуні та невід'ємну швидкість.",
paths:["src/main/java/ua/nubip/kn24003p/lab6/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab6/Engine.java","src/main/java/ua/nubip/kn24003p/lab6/Car.java","src/main/java/ua/nubip/kn24003p/lab6/Lab6.java"],explanation:"Vehicle містить protected-стан і методи прискорення/гальмування. Engine є окремим об'єктом, а Car агреґує його посиланням. @Override showInfo замінює реалізацію базового класу, а super і this демонструють доступ до суперкласу та поточного об'єкта."},
7:{title:"ЛР7. Абстрактні класи та інтерфейси",
goal:"Продемонструвати абстракцію, інтерфейси та кратне реалізаційне наслідування.",
task:"Створити пакет lab7. Vehicle — abstract-клас зі звичайними та abstract-методами. Drivable і Serviceable — інтерфейси. Car успадковує Vehicle і реалізує обидва інтерфейси. Зберегти агрегацію Engine, конструктори, перевантаження і перевизначення та продемонструвати поліморфізм через посилання Vehicle, Drivable і Serviceable.",
paths:["src/main/java/ua/nubip/kn24003p/lab7/Vehicle.java","src/main/java/ua/nubip/kn24003p/lab7/Engine.java","src/main/java/ua/nubip/kn24003p/lab7/Car.java","src/main/java/ua/nubip/kn24003p/lab7/Drivable.java","src/main/java/ua/nubip/kn24003p/lab7/Serviceable.java","src/main/java/ua/nubip/kn24003p/lab7/Lab7.java"],explanation:"Vehicle є абстрактним і не створює об'єкт напряму. Car реалізує контракти Drivable та Serviceable одночасно. Операції демонструються через посилання різних типів, а Engine передається в Car окремо."}
};

function theory(n){
 if(n==="1")return `<h3>Повні теоретичні відповіді</h3>
<p><b>1. Види трансляції.</b> Компіляція перетворює вихідний текст у машинний або проміжний код до запуску. Інтерпретація послідовно читає й виконує команди через інтерпретатор. Java-компілятор перетворює <code>.java</code> у platform-independent bytecode <code>.class</code>, JVM інтерпретує його або компілює JIT у машинний код.</p>
<p><b>2. Синтаксичні і семантичні помилки.</b> Синтаксична помилка порушує граматику мови, наприклад пропущена крапка з комою. Семантична помилка логічно або типово неправильна, наприклад присвоєння <code>String</code> змінній <code>int</code> або ділення за відсутнього сенсу змінної.</p>
<p><b>3. Кросплатформність Java.</b> Після компіляції програма містить байткод, а не машинний код конкретної ОС. На кожній ОС встановлюється відповідна JVM, яка завантажує клас і виконує байткод.</p>
<p><b>4. Ідентифікатор, змінна і ініціалізація.</b> Ідентифікатор — унікальне у межах області видимості ім'я типу, змінної чи методу. Змінна має ім'я, тип і поточне значення та може змінюватися при присвоєнні. Ініціалізація задає початкове значення до/під час оголошення.</p>
<p><b>5. Цілі типи Java.</b> Є byte (8 біт), short (16), int (32), long (64). Розширення <code>byte b=2; int i=b;</code> відбувається автоматично. Звуження <code>int i=300; byte b=(byte)i;</code> потребує явного приведення й може змінити значення.</p>`;
 if(n==="2")return `<h3>Повні теоретичні відповіді</h3>
<p><b>1. Вбудовані логічні операції.</b> У Java є ! (NOT), &amp;&amp; (AND зі скороченням), || (OR зі скороченням), побітові &amp;, |, ^ та тернарний оператор ?:.</p>
<p><b>2. Імплікація.</b> Вираз імплікації <code>A → B</code> рівносильний <code>!A || B</code>.</p>
<p><b>3. Кон'юнкція та XOR.</b> Кон'юнкція істинна лише за true &amp;&amp; true. Виключне АБО хибне, якщо операнди однакові: false^false або true^true.</p>
<p><b>4. Повне і скорочене розгалуження.</b> Повне розгалуження має гілку else для всіх варіантів відмінних від if. Скорочене містить if без обов'язкового else.</p>
<p><b>5. break і default.</b> break завершує поточний switch або цикл і передає керування після нього. default містить альтернативну логіку switch, якщо жодне case не збіглося.</p>`;
 if(n==="3")return `<h3>Повні теоретичні відповіді</h3>
<p><b>1. Конструкція обробки винятків.</b> try описує небезпечний код, catch перехоплює конкретний тип і відновлює виконання, finally гарантує завершальні дії. throw явно створює виняток.</p>
<p><b>2. Кілька блоків catch.</b> Вони потрібні для різних типів помилок, кожному з яких відповідає окремий спосіб повідомлення або відновлення.</p>
<p><b>3. Блок finally.</b> Він виконуються після try/catch незалежно від успіху або винятку і призначений для звільнення ресурсів або завершальних дій.</p>`;
 if(n==="4")return `<h3>Теоретичні відомості</h3><p>Цикл for має заголовок зі лічильником, перевіркою умови та зміною кроку. Цикл while перевіряє умову перед кожною ітерацією і потребує явної зміни лічильника. Пропуск реалізується continue. Значення x обчислюється за номером i формулою -15+i*0.6, що усуває накопичення похибки. Відсутня штучна точка 7.4; остання значуща точка — 7.2.</p>`;
 if(n==="5")return `<h3>Повні теоретичні відповіді</h3><p><b>Клас і об'єкт.</b> Клас — шаблон типу, а об'єкт — конкретний екземпляр у пам'яті.</p><p><b>Атрибути й методи.</b> Атрибути зберігають стан, методи описують поведінку. Виклик здійснюється через посилання <code>object.method()</code>.</p><p><b>get/set і типи методів.</b> Getter повертає типізоване значення, setter має void і записує поле. Типізований метод повинен повернути <code>return</code>, void — не повертає значення.</p><p><b>Конструктори і перевантаження.</b> Конструктор має ім'я класу й не має типу повернення. Перевантаження має різні параметри при однаковому імені.</p><p><b>Static і пакети.</b> Static належить класу, а не окремому екземпляру. Пакети організують простір імен і модульність.</p>`;
 if(n==="6")return `<h3>Повні теоретичні відповіді</h3><p><b>1. Базові принципи ООП.</b> Абстракція виділяє суттєві характеристики, інкапсуляція приховує стан, успадкування повторно використовує базову поведінку, поліморфізм викликає відповідну реалізацію через базове посилання.</p><p><b>2. Перевантаження і перевизначення.</b> Перевантаження змінює параметри одного імені в межах класу. Перевизначення замінює реалізацію успадкованого методу і позначається @Override.</p><p><b>3. Агрегація і композиція.</b> Агрегація — це посилання на незалежний об'єкт; Engine передається в Car окремо. Композиція — частина створюється і знищується разом із власником.</p><p><b>4. private і protected.</b> private доступний лише класу-власнику. protected доступний пакету та нащадкам поза пакетом.</p><p><b>5. super і this.</b> this посилається на поточний об'єкт або викликає інший конструктор класу; super звертається до елементів або конструкторів суперкласу.</p>`;
 return `<h3>Повні теоретичні відповіді</h3><p><b>1. Звичайний і абстрактний клас.</b> Звичайний клас повністю реалізований і може створювати екземпляри. Абстрактний клас може містити abstract-методи без тіло і не може бути створений напряму.</p><p><b>2. Абстрактний клас і інтерфейс.</b> Абстрактний клас — єдиний базовий тип із станом і звичайними методами. Інтерфейс описує контракт ролі, у сучасній Java може містити default/static методи.</p><p><b>3. Кратне успадкування.</b> Java не дозволяє успадковувати декілька класів, але клас може реалізувати довільну кількість інтерфейсів, тим самим отримуючи кратні ролі.</p>`;
}

function initLab(){
 const n=document.body.dataset.lab;if(!n)return;
 const info=labInfo[n];
 $("#labTitle").textContent=info.title;
 $("#goal").textContent=info.goal;
 $("#task").textContent=info.task;
 const assignment=$("#assignment");
 if(assignment){
  let full=assignment.querySelector(".full-condition");
  if(!full){full=document.createElement("div");full.className="full-condition";assignment.appendChild(full);}
  full.innerHTML=n==="1"?`<h3>Повна умова варіанта №2</h3><p>L = cot(c)^2 + (2*x^3 + 5)/sqrt(c + 7). Прийняти c=1.0, x вводити Scanner, кути в радіанах, котангенс через cos(c)/sin(c).</p>`:
   n==="2"?`<h3>Повна умова варіанта №2</h3><p>Перевірити c&gt;-7, |sin(c)|&gt;1e-12 і Double.isFinite(x/c). Недопустимі дані не обчислювати. Повідомляти конкретну причину.</p>`:
   n==="3"?`<h3>Повна умова варіанта №2</h3><p>Обробити букви, порожні рядки, некоректні числа, NaN, Infinity та ОДЗ через try/catch/finally/throw. Програма повинна продовжити роботу без аварійного завершення.</p>`:
   n==="4"?`<h3>Повна умова варіанта №2</h3><p>N=2: проміжок [-15;7.4], крок 0.6, фактичні точки для i=0…37 включають 38 значень до x=7.2. Реалізувати незалежні for і while.</p>`:
   n==="5"?`<h3>Повна умова варіанта №2</h3><p>Створити пакет lab5 і Expression у lab5.model. Реалізувати інкапсуляцію, два конструктори, усі getters/setters, статичний і нестатичний calculate, ОДЗ і лічильник.</p>`:
   n==="6"?`<h3>Повна умова варіанта №2</h3><p>Реалізувати Vehicle, Engine, Car: успадкування, агрегацію, інкапсуляцію, перевантаження, перевизначення, super/this і поліморфізм. Прискорення можливе лише для запущеного двигуна.</p>`:
   `<h3>Повна умова варіанта №2</h3><p>Car успадковує abstract Vehicle і реалізує Drivable та Serviceable. Зберегти агрегацію Engine і продемонструвати поліморфізм через посилання Vehicle, Drivable, Serviceable.</p>`;
 }
 $("#theory").innerHTML=theory(n);
 const code=$("#code");
 if(code){
  let files=$("#sourceFiles");if(!files){files=document.createElement("div");files.id="sourceFiles";code.appendChild(files);}
  const oldActions=code.querySelector(".code-actions");if(oldActions)oldActions.remove();
  const oldPre=code.querySelector("pre");if(oldPre)oldPre.remove();
  initSourceFiles(info.paths);
  let explanation=$("#codeExplanation");
  if(!explanation){explanation=document.createElement("section");explanation.id="codeExplanation";explanation.className="panel code-explanation";code.appendChild(explanation);}
  explanation.innerHTML=`<h3>Пояснення роботи програми</h3><p>${info.explanation}</p>`;
 }
 const view=$("#reportView");if(view)view.href="/api/report?name=Lab"+n+".md";
 setupActions(n);
}

function setupActions(n){
 const run=$("#run");if(!run)return;
 run.onclick=async()=>{
  $("#console").textContent="";
  try{
   if(n==="1"||n==="2"||n==="3"||n==="5"){
    const data=await api("/api/lab"+n,{x:$("#x").value,c:$("#c").value});print(JSON.stringify(data,null,2));
   }else if(n==="4"){
    const data=await api("/api/lab4",{c:$("#c").value});renderLab4(data);
   }else if(n==="6"){
    const data=await api("/api/lab6/action",{action:$("#lab6Action").value,value:$("#lab6Value").value,brand:$("#brand")?.value,year:$("#year")?.value,doors:$("#doors")?.value,engineType:$("#engineType")?.value,power:$("#power")?.value,volume:$("#volume")?.value});print(JSON.stringify(data,null,2));
   }else if(n==="7"){
    const data=await api("/api/lab7/action",{action:$("#lab7Action").value,value:$("#lab7Value").value,brand:$("#brand")?.value,year:$("#year")?.value,doors:$("#doors")?.value,engineType:$("#engineType")?.value,power:$("#power")?.value,volume:$("#volume")?.value});print(JSON.stringify(data,null,2));
   }
  }catch(e){print(e.message,true)}
 };
}
function renderLab4(data){
 print("38 ітерацій: "+data.iterations+", виконано="+data.executed+", пропущено="+data.skipped);
 const wrap=$("#lab4Table");
 let html="<table><thead><tr><th>№</th><th>x</th><th>c</th><th>L</th><th>Статус</th></tr></thead><tbody>";
 data.forRows.forEach(r=>{
  html+=`<tr><td>${r.iteration}</td><td>${r.x.toFixed(6)}</td><td>${r.c.toFixed(6)}</td><td>${Number.isFinite(r.result)?r.result.toFixed(6):"-"}</td><td>${r.status}</td></tr>`;
 });
 wrap.innerHTML=html+"</tbody></table>";
 drawChart(data.forRows);
}
function drawChart(rows){
 const canvas=$("#chart");if(!canvas)return;
 const ctx=canvas.getContext("2d");canvas.width=900;canvas.height=320;
 ctx.clearRect(0,0,900,320);
 const valid=rows.filter(r=>Number.isFinite(r.result));if(!valid.length)return;
 const xs=valid.map(r=>r.x),ys=valid.map(r=>r.result);
 const minX=Math.min(...xs),maxX=Math.max(...xs),minY=Math.min(...ys),maxY=Math.max(...ys);
 ctx.strokeStyle="#9b5de5";ctx.lineWidth=3;ctx.beginPath();
 valid.forEach((r,i)=>{
  const x=45+(r.x-minX)/(maxX-minX||1)*830;
  const y=280-(r.result-minY)/(maxY-minY||1)*240;
  i?ctx.lineTo(x,y):ctx.moveTo(x,y);
 });
 ctx.stroke();
}

themeInit();
document.addEventListener("DOMContentLoaded",()=>{
 bindTheme();bindTabs();initLab();
});
