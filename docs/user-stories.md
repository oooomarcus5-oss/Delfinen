# User stories – Delfinen

Alle user stories ligger også som issues på [boardet](https://github.com/users/oooomarcus5-oss/projects/1).
Status er tjekket ved at bruge programmet. "Menu" viser, hvilket menupunkt funktionen ligger under.

## Overblik

| US | Titel | Krav | Menu | Status |
|---|---|---|---|---|
| US01 | Opret nyt medlem | F1 | 1 | ✅ Færdig |
| US02 | Vælg medlemskabstype | F1 | 1 | ✅ Færdig |
| US03 | Vælg discipliner til konkurrencesvømmer | F2 | 1 | ✅ Færdig |
| US04 | Tildel medlemsnummer | F3 | 1 | ✅ Færdig |
| US05 | Se medlemsoversigt | F4 | 5 | ✅ Færdig |
| US06 | Beregn kontingent | F5 | 5 | ✅ Færdig |
| US07 | Se forventet kontingentindtægt | F6 | 7 | ✅ Færdig |
| US08 | Registrer kontingentbetaling | F7 | 8 | ✅ Færdig |
| US09 | Se medlemmer i restance | F8 | 9 | ✅ Færdig |
| US10 | Se junior- og seniorhold | F9 | 6 | ✅ Færdig |
| US11 | Registrer træningsresultat | F10 | 10, 11 | ✅ Færdig |
| US12 | Registrer stævneresultat | F11 | 12, 13 | ✅ Færdig |
| US13 | Se svømmers resultater | F12 | 15 | ✅ Færdig |
| US14 | Se top 5-svømmere | F13 | 14 | ✅ Færdig |
| US15 | Gem og indlæs data | F14 | – | ✅ Færdig |
| U1–U9 | Frivillige udvidelser | – | – | ❌ Ikke nået |

---

## Formanden

### US01 – Opret nyt medlem ✅
Som formand vil jeg kunne oprette et nyt medlem med navn og fødselsdato, så klubben kan registrere nye medlemmer.

**Acceptkriterier**
- Givet at formanden indtaster navn og en gyldig fødselsdato, når medlemmet oprettes, så bliver medlemmet gemt.
- Givet at formanden indtaster en ugyldig fødselsdato, når medlemmet oprettes, så vises en fejlbesked.
- Givet at medlemmet oprettes, så får medlemmet automatisk et medlemsnummer.

### US02 – Vælg medlemskabstype ✅
Som formand vil jeg kunne vælge, om et medlem skal være aktivt eller passivt medlem, så klubben kan holde styr på medlemskabstyperne.

**Acceptkriterier**
- Givet at formanden opretter et medlem, når medlemskabstypen vælges, så kan der vælges aktiv eller passiv.
- Givet at medlemmet er passivt, så skal medlemmet ikke være motionist eller konkurrencesvømmer.
- Givet at medlemmet er aktivt, så skal der vælges motionist eller konkurrencesvømmer.

### US03 – Vælg discipliner til konkurrencesvømmer ✅
Som formand vil jeg kunne vælge svømmediscipliner til en konkurrencesvømmer, så træneren kan se, hvilke discipliner svømmeren deltager i.

**Acceptkriterier**
- Givet at et medlem er konkurrencesvømmer, når medlemmet oprettes, så skal der vælges mindst én disciplin.
- Givet at der vælges discipliner, så kan man vælge butterfly, crawl, rygcrawl og brystsvømning.
- Givet at ingen disciplin vælges, så kan konkurrencesvømmeren ikke oprettes.

### US04 – Tildel medlemsnummer ✅
Som formand vil jeg have, at systemet automatisk tildeler et unikt medlemsnummer, så hvert medlem kan identificeres.

**Acceptkriterier**
- Givet at et nyt medlem oprettes, når medlemmet gemmes, så tildeler systemet et medlemsnummer.
- Givet at der allerede findes medlemmer, så må det nye medlemsnummer ikke være brugt før.
- Givet at et medlem meldes ud, så må medlemsnummeret ikke genbruges.

> Udmeldelse (U2) er ikke lavet. Numrene tælles kun op og bliver aldrig genbrugt, også efter genstart.

### US05 – Se medlemsoversigt ✅
Som formand vil jeg kunne se en liste over alle medlemmer, så jeg kan få overblik over klubbens medlemmer.

**Acceptkriterier**
- Givet at der findes medlemmer, når formanden åbner medlemsoversigten, så vises alle medlemmer.
- Oversigten viser medlemsnummer, navn og alder.
- Oversigten viser, om medlemmet er junior eller senior.
- Oversigten viser, om medlemmet er passivt, motionist eller konkurrencesvømmer.
- Alderen beregnes ud fra fødselsdatoen.

## Kassereren

### US06 – Beregn kontingent ✅
Som kasserer vil jeg kunne se hvert medlems årlige kontingent, så jeg ved, hvor meget hvert medlem skal betale.

**Acceptkriterier**
- Givet at medlemmet er aktivt og under 18 år, så er kontingentet 1.000 kr.
- Givet at medlemmet er aktivt og mellem 18 og 59 år, så er kontingentet 1.600 kr.
- Givet at medlemmet er aktivt og mindst 60 år, så er kontingentet 1.200 kr.
- Givet at medlemmet er passivt, så er kontingentet 500 kr. uanset alder.
- Alderen beregnes ud fra fødselsdatoen.

> Testet med JUnit 5 i `MemberFeeTest`: alle fire takster og grænserne ved 18 og 60 år.

### US07 – Se forventet kontingentindtægt ✅
Som kasserer vil jeg kunne se den samlede forventede kontingentindtægt, så jeg kan få overblik over klubbens forventede indtægter.

**Acceptkriterier**
- Givet at der findes medlemmer, når kassereren åbner oversigten, så vises summen af alle medlemmers årlige kontingenter.
- Både betalte og ikke-betalte kontingenter skal medregnes.
- Beløbet skal beregnes ud fra hvert medlems kontingent.

### US08 – Registrer kontingentbetaling ✅
Som kasserer vil jeg kunne registrere, at et medlem har betalt sit kontingent, så systemet kan holde styr på betalingerne.

**Acceptkriterier**
- Givet at et medlem ikke har betalt, når kassereren registrerer betalingen, så ændres medlemmets betalingsstatus til betalt.
- Givet at medlemsnummeret ikke findes, så vises en fejlbesked.
- Givet at betalingen er registreret, så skal betalingsstatus gemmes.

### US09 – Se medlemmer i restance ✅
Som kasserer vil jeg kunne se en liste over medlemmer i restance, så jeg kan følge op på manglende betalinger.

**Acceptkriterier**
- Givet at et medlem ikke har betalt årets kontingent, så skal medlemmet vises på restancelisten.
- Listen skal vise medlemsnummer, navn og skyldige beløb.
- Givet at et medlem har betalt, så må medlemmet ikke længere stå på restancelisten.
- Hvis ingen medlemmer er i restance, vises en besked om dette.

## Træneren

### US10 – Se junior- og seniorhold ✅
Som træner vil jeg kunne se junior- og seniorholdet hver for sig, så jeg kan få overblik over konkurrencesvømmerne.

**Acceptkriterier**
- Givet at der findes konkurrencesvømmere under 18 år, så vises de på juniorholdet.
- Givet at der findes konkurrencesvømmere på 18 år eller derover, så vises de på seniorholdet.
- Oversigten viser svømmernes navne og aktive discipliner.
- Motionister og passive medlemmer må ikke vises på holdene.

### US11 – Registrer træningsresultat ✅
Som træner vil jeg kunne registrere en træningstid for en konkurrencesvømmer, så jeg kan følge svømmerens udvikling.

**Acceptkriterier**
- Givet at svømmeren er aktiv i disciplinen, når en tid registreres, så gemmes tiden og datoen.
- Givet at den nye tid er bedre end den tidligere bedste tid, så bliver den nye tid registreret som bedste tid.
- Givet at den nye tid er dårligere end den tidligere bedste tid, så beholdes den gamle bedste tid.
- Givet at svømmeren ikke er aktiv i disciplinen, så afvises registreringen.
- Tiden registreres med hundrededele af et sekund.

### US12 – Registrer stævneresultat ✅
Som træner vil jeg kunne registrere en svømmers stævneresultat, så klubben kan holde styr på svømmerens konkurrenceresultater.

**Acceptkriterier**
- Givet at træneren registrerer et stævneresultat, så skal stævnets navn, dato, disciplin, placering og tid gemmes.
- Givet at svømmeren ikke er aktiv i disciplinen, så afvises registreringen.
- Givet at resultatet er registreret, så skal det kunne ses i svømmerens resultater.

### US13 – Se svømmers resultater ✅
Som træner vil jeg kunne se en konkurrencesvømmers resultater, så jeg kan vurdere svømmerens præstationer.

**Acceptkriterier**
- Givet at træneren vælger en konkurrencesvømmer, så vises svømmerens bedste træningstid i hver disciplin.
- Den bedste træningstid vises sammen med datoen.
- Alle svømmerens stævneresultater vises.
- Stævneresultater viser stævnets navn, dato, disciplin, placering og tid.
- Givet at svømmeren ikke findes, så vises en fejlbesked.

### US14 – Se top 5-svømmere ✅
Som træner vil jeg kunne se top 5-svømmere inden for hver disciplin, så jeg kan udvælge de bedste svømmere til konkurrencer.

**Acceptkriterier**
- Givet at træneren vælger en disciplin, så vises top 5 for juniorer og top 5 for seniorer hver for sig.
- Listen sorteres efter bedste træningstid, hvor den hurtigste tid står øverst.
- Hver svømmer må kun optræde én gang på hver liste.
- Kun konkurrencesvømmere, der er aktive i disciplinen og har en registreret træningstid, må medtages.
- Hvis der er færre end fem svømmere med en tid, vises alle de tilgængelige svømmere.
- Listen viser navn, tid og dato.

## Alle

### US15 – Gem og indlæs data ✅
Som bruger vil jeg have, at systemet automatisk gemmer og indlæser alle data, så klubbens oplysninger ikke går tabt, når programmet lukkes.

**Acceptkriterier**
- Givet at et medlem oprettes, så gemmes medlemsoplysningerne i en tekstfil.
- Givet at en betaling registreres, så gemmes betalingsstatus.
- Givet at trænings- eller stævneresultater registreres, så gemmes resultaterne.
- Givet at programmet startes, så indlæses alle tidligere gemte data.
- Givet at datafilen ikke findes, så starter programmet med en tom klub.
- Givet at programmet lukkes og startes igen, så er tidligere gemte oplysninger stadig tilgængelige.

---

## Udvidelser (U1–U9) – ikke nået

Vi valgte at gøre F1–F14 færdige og testede først, som projektbeskrivelsen anbefaler. Ingen af udvidelserne U1–U9 er lavet.

## Vores egne beslutninger

| Spørgsmål | Beslutning |
|---|---|
| Hvordan tastes og gemmes tider? | Som et helt tal i hundrededele af et sekund, fx `6532` = 1:05,32. Så kan tider sammenlignes og sorteres uden afrundingsfejl. |
| Hvad sker der med en træningstid, der ikke er en ny bedste tid? | Den gemmes i svømmerens historik, men den bedste tid er uændret, og træneren får besked om det. Den bedste tid regnes ud fra alle registrerede tider. |
| Hvornår gemmes data? | Når man afslutter med menupunkt 0. Lukkes programmet på anden måde, gemmes ændringerne fra den kørsel ikke. |
| Navne i koden | Koden er på engelsk, fx `SwimDiscipline` med `BUTTERFLY`, `CRAWL`, `BACKSTROKE` og `BREASTSTROKE`. Brugerfladen er på dansk. |
| Træner | Træneren er med i domænemodellen, fordi den hører til klubben. Den er ikke en klasse i programmet, fordi U4 (træner pr. hold) ikke er lavet. |
| Ugyldige linjer i datafilerne | Bliver sprunget over ved indlæsning, og brugeren får vist en advarsel med antallet af linjer. |
