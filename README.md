# OOP Tasks

Այս նախագիծը պարունակում է Java-ով գրված առանձին կոնսոլային հավելվածներ, որոնք նախատեսված են Object-Oriented Programming (OOP) սկզբունքները սովորելու և գործնականում ամրապնդելու համար։

Յուրաքանչյուր հավելված առանձին IntelliJ IDEA module է և կարող է գործարկվել անկախ մյուսներից։

**Կարևոր է․** մի՛ գործարկիր նախագծի հիմնական (root) թղթապանակը որպես մեկ ընդհանուր Java module։ Յուրաքանչյուր ենթաթղթապանակ առանձին module է՝ իր սեփական `main` դասով։

## Project Structure

```text
oop_tasks/
├── README.md
├── .gitignore
├── vehicle-rental-management/
│   ├── README.md
│   ├── vehicle-rental-management.iml
│   └── src/
├── bank-system/
│   ├── README.md
│   ├── bank-system.iml
│   └── src/
└── oop-exercises/
    ├── README.md
    ├── TODO.md
    ├── oop-exercises.iml
    └── src/
        └── exercises/
```

## Run/Debug Configurations

IntelliJ IDEA-ում յուրաքանչյուր հավելվածի համար անհրաժեշտ է ստեղծել առանձին Run Configuration։

Բացիր՝

`Run → Edit Configurations...`

Այնուհետև սեղմիր `+` և ընտրիր `Application`։

### Configuration 1: Vehicle Rental Management

Օգտագործիր հետևյալ կարգավորումները․

| Setting | Value |
|---|---|
| Name | `Vehicle Rental Management` |
| Main class | `Main` |
| Module | `vehicle-rental-management` |
| JRE | Project default JDK |
| Program arguments | Leave empty |
| VM options | Leave empty |

**Working directory:**

```text
vehicle-rental-management
```

### Configuration 2: Bank System

| Setting | Value |
|---|---|
| Name | `Bank System` |
| Main class | `MainBank` |
| Module | `bank-system` |
| JRE | Project default JDK |
| Program arguments | Leave empty |
| VM options | Leave empty |

**Working directory:**

```text
bank-system
```

### Build and Run Settings

Երկու configuration-ների համար էլ օգտագործիր հետևյալ կարգավորումները․

- Before launch: `Build`
- Activate tool window: Enabled

Եթե `Build` տարբերակը բացակայում է՝

1. Սեղմիր `+`՝ Before launch բաժնում։
2. Ընտրիր `Build`։
3. Սեղմիր `OK`։

## Starting the Applications

Configuration-ները ստեղծելուց հետո՝

1. Բացիր IntelliJ IDEA-ի վերևի աջ հատվածում գտնվող Run Configuration ցանկը։
2. Ընտրիր անհրաժեշտ հավելվածը։
3. Սեղմիր կանաչ `Run` կոճակը։

`Debug` կոճակը կարող ես օգտագործել, եթե ցանկանում ես աշխատել breakpoints-ով և ուսումնասիրել ծրագրի կատարման ընթացքը։

---

## OOP Exercises

`oop-exercises`-ը նախագծի առանձին module-ն է, որը պարունակում է 10 թեմատիկ վարժություն՝ հայերեն հրահանգներով։

Յուրաքանչյուր թեմա գտնվում է իր առանձին package-ում՝ `exercises` փաթեթի ներսում։

Այս module-ում կան բազմաթիվ `main` դասեր, հետևաբար մեկ ընդհանուր Run Configuration չկա։ Յուրաքանչյուր թեմայի `Demo` և `Checks` դասերը գործարկվում են առանձին։

### Exercise List

| Package | Topic | Runnable Classes |
|---|---|---|
| `exercises.classes` | Classes, Instance and Static | `ClassesDemo`, `ClassesChecks` |
| `exercises.strings` | Strings, `==`, `equals()`, `intern()` | `StringsDemo`, `StringsChecks` |
| `exercises.encapsulation` | Encapsulation (`BankAccount`) | `EncapsulationDemo`, `EncapsulationChecks` |
| `exercises.equality` | `equals()` and `hashCode()` (`Product`) | `EqualityDemo`, `EqualityChecks` |
| `exercises.collections` | `List`, `Set`, `Map` | `CollectionsDemo`, `CollectionsChecks` |
| `exercises.interfaces` | Interfaces (`Shape`) | `InterfacesDemo`, `InterfacesChecks` |
| `exercises.inheritance` | Inheritance, `super()` | `InheritanceDemo`, `InheritanceChecks` |
| `exercises.polymorphism` | Polymorphism (`Animal`) | `PolymorphismDemo`, `PolymorphismChecks` |
| `exercises.copying` | Shallow Copy and Deep Copy | `CopyingDemo`, `CopyingChecks` |
| `exercises.relationships` | Aggregation and Composition | `RelationshipsDemo`, `RelationshipsChecks` |

### Exercise Documentation

Առաջադրանքների ամբողջական ցանկը, TODO համարները և լրացուցիչ հարցերը կարող ես գտնել՝

- [TODO.md – Exercise Tasks](https://github.com/tigran-coursers/oop_tasks/blob/master/oop-exercises/TODO.md)
- [README.md – Detailed Instructions](https://github.com/tigran-coursers/oop_tasks/blob/master/oop-exercises/README.md)

### Running OOP Exercises in IntelliJ IDEA

1. Եթե `oop-exercises` module-ը բացակայում է Project panel-ում, ընտրիր՝

   `File → New → Module from Existing Sources...`

2. Ընտրիր `oop-exercises` թղթապանակը կամ `oop-exercises.iml` ֆայլը։

3. Համոզվիր, որ `oop-exercises/src` թղթապանակը նշված է որպես `Sources Root`։

4. Բացիր ցանկացած վարժության Demo դասը, օրինակ՝

   `oop-exercises/src/exercises/strings/StringsDemo.java`

5. Աջ սեղմիր ֆայլի վրա և ընտրիր՝

   `Run 'StringsDemo.main()'`

6. Նույն կերպ կարող ես գործարկել `StringsChecks` դասը՝ վարժության արդյունքները ստուգելու համար։

### Running from the Terminal

**macOS / Linux**

Նախ մուտք գործիր `oop-exercises` թղթապանակ՝

```bash
cd oop-exercises
```

Կոմպիլացրու բոլոր Java ֆայլերը՝

```bash
javac -encoding UTF-8 -d out $(find src -name '*.java')
```

Գործարկիր անհրաժեշտ դասը՝

```bash
java -Dstdout.encoding=UTF-8 -cp out exercises.strings.StringsDemo
```

Ստուգումների համար՝

```bash
java -Dstdout.encoding=UTF-8 -cp out exercises.strings.StringsChecks
```

Բոլոր ստուգումները գործարկելու համար՝

```bash
java -Dstdout.encoding=UTF-8 -cp out exercises.AllChecks
```

**Windows**

Մուտք գործիր `oop-exercises` թղթապանակ և տերմինալում կատարիր՝

```cmd
chcp 65001
```

Ստեղծիր Java ֆայլերի ցանկը՝

```cmd
dir /s /b src\*.java > sources.txt
```

Կոմպիլացրու նախագծի բոլոր Java ֆայլերը՝

```cmd
javac -encoding UTF-8 -d out @sources.txt
```

Գործարկիր վարժությունը՝

```cmd
java -Dstdout.encoding=UTF-8 -cp out exercises.strings.StringsDemo
```

## Additional Notes

- Յուրաքանչյուր module ունի իր սեփական `README.md` ֆայլը՝ առաջադրանքների և գործարկման հրահանգներով։
- Յուրաքանչյուր հավելված պետք է գործարկվի իր սեփական `main` դասից։
- Module-ները միմյանցից անկախ են և չեն օգտագործում ընդհանուր կոդ։
- `oop-exercises` module-ի գեներացված `out/` թղթապանակն արդեն ներառված է `.gitignore` ֆայլում և չի ավելացվի Git repository։

**Happy Coding!**
