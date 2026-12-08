# Delfinen – medlemssystem for svømmeklubben Delfinen

**Gruppe:** 7

## Medlemmer

| Fornavn | GitHub |
|---|---|
| Omar | [oooomarcus5-oss](https://github.com/oooomarcus5-oss) |
| Sofus | [SofusLundgaard](https://github.com/SofusLundgaard) |
| Marcus | [Marcusrf10](https://github.com/Marcusrf10) |
| Hannibal | [Hannibal1602](https://github.com/Hannibal1602) |

## Board

https://github.com/users/oooomarcus5-oss/projects/1

## Sådan startes programmet

Kræver Java 21 eller nyere.

**I IntelliJ:** Åbn mappen som Maven-projekt, og kør `Main` i `src/main/java/Main.java`.

**Fra terminalen** (i projektets rodmappe):

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out Main
```

Programmet læser og skriver `Members.csv`, `TrainingResults.csv` og `CompetitionResults.csv` i den mappe, det startes fra. Start det derfor fra projektets rodmappe, så eksempeldataene bliver indlæst. Hvis filerne ikke findes, starter programmet med en tom klub. Data gemmes, når man afslutter med menupunkt **0**.

### Eksempeldata

De medfølgende CSV-filer indeholder 18 medlemmer:

- 12 konkurrencesvømmere (6 juniorer, 6 seniorer, heraf én over 60 år) med træningstider og stævneresultater
- 4 motionister (junior, senior og over 60 år)
- 2 passive medlemmer

### Tests

JUnit 5-tests ligger i `src/test/java`. De dækker blandt andet kontingentberegningen: alle fire takster og grænserne ved 18 og 60 år. Kør dem i IntelliJ ved at højreklikke på `src/test/java` og vælge **Run 'All Tests'**, eller med `mvn test`.

## Kode

| Package | Indhold |
|---|---|
| `ui` | `Userinterface`: menu, input og output (den eneste klasse med `System.out` og `Scanner`) |
| `domainmodel` | `Controller`, `MemberCollection`, `Member`, `CompetitiveMember`, resultater og enums |
| `datasource` | `FileHandler`: gemmer og indlæser CSV-filerne |

Dokumentation i [`docs/`](docs):

- [Domænemodel](docs/delfinen_domaenemodel.pdf)
- [Designklassediagram](docs/designklassediagram.md)
- [User stories og status](docs/user-stories.md)

## Krav

Alle krav er tjekket ved at bruge programmet.

### Funktionelle krav

| Krav | Beskrivelse | Status |
|---|---|---|
| F1 | Opret medlem med navn, fødselsdato og aktivitetsform | ✅ |
| F2 | En konkurrencesvømmer skal have mindst én disciplin | ✅ |
| F3 | Hvert nyt medlem får et unikt medlemsnummer | ✅ |
| F4 | Liste over alle medlemmer med nummer, navn, alder, junior/senior og aktivitetsform | ✅ |
| F5 | Hvert medlems kontingent, beregnet efter reglerne | ✅ |
| F6 | Forventet samlet kontingentindtægt | ✅ |
| F7 | Registrér, at et medlem har betalt | ✅ |
| F8 | Restanceliste med medlemsnummer, navn og beløb | ✅ |
| F9 | Junior- og seniorholdet hver for sig, med discipliner | ✅ |
| F10 | Registrér træningstid med dato. Besked om det er en ny bedste tid eller ej | ✅ |
| F11 | Registrér stævneresultat: stævne, dato, disciplin, placering og tid | ✅ |
| F12 | Én svømmers resultater: bedste træningstid pr. disciplin og alle stævneresultater | ✅ |
| F13 | Top 5 for juniorer og for seniorer i en valgt disciplin | ✅ |
| F14 | Luk programmet, start det igen – intet er gået tabt | ✅ |

### Ikke-funktionelle krav

| Krav | Status |
|---|---|
| Objektorienteret design og packages (`ui`, `domainmodel`, `datasource`) | ✅ |
| UI adskilt fra logik: `System.out` og `new Scanner(System.in)` findes kun i `Userinterface` | ✅ |
| Tekstbaseret brugerflade på dansk, kode på engelsk | ✅ |
| Data i tekstfiler (CSV) med eksempeldata: 18 medlemmer af alle slags | ✅ |
| JUnit 5-tests af kontingentberegningen (alle fire takster og grænserne ved 18 og 60 år) | ✅ |
| Robusthed: går ikke ned på forkert input, og mangler datafilen, starter programmet med en tom klub | ✅ |

### Udvidelser (frivillige)

Vi har prioriteret at få F1–F14 færdige og testede. Ingen af udvidelserne er lavet.

| Nr. | Udvidelse | Status |
|---|---|---|
| U1 | Ret et medlems oplysninger | ❌ Ikke lavet |
| U2 | Meld et medlem ud | ❌ Ikke lavet |
| U3 | Start et nyt kontingentår | ❌ Ikke lavet |
| U4 | Træner pr. hold vist på holdoversigten | ❌ Ikke lavet |
| U5 | Top 5 ud fra både trænings- og stævnetider | ❌ Ikke lavet |
| U6 | Søg efter medlem på navn | ❌ Ikke lavet |
| U7 | Sortér medlemslisten efter navn, alder eller medlemsnummer | ❌ Ikke lavet |
| U8 | Vælg rolle ved opstart og se kun sin egen menu | ❌ Ikke lavet |
| U9 | Se indbetalt indtil nu og hvad der mangler | ❌ Ikke lavet |

## Kendte begrænsninger

- Data gemmes kun, når man afslutter med menupunkt **0**. Går programmet ned, eller lukkes vinduet, gemmes ændringerne fra den kørsel ikke.
- Tider indtastes og vises i hundrededele af et sekund (fx `6532` = 1:05,32).
