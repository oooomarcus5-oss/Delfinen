# User stories – Delfinen

Status er tjekket ved at bruge programmet. Menupunktet viser, hvor man finder funktionen.
Hver user story er et issue på GitHub, og acceptkriterierne står i issuet.

| US | User story | Krav | Menu | Status |
|---|---|---|---|---|
| US01 | Som formand vil jeg kunne oprette et nyt medlem med navn og fødselsdato, så klubben kan registrere nye medlemmer. | F1 | 1 | ✅ Færdig |
| US02 | Som formand vil jeg kunne vælge, om et medlem skal være aktivt eller passivt medlem, så klubben kan holde styr på medlemskabstyperne. | F1 | 1 | ✅ Færdig |
| US03 | Som formand vil jeg kunne vælge svømmediscipliner til en konkurrencesvømmer, så træneren kan se, hvilke discipliner svømmeren deltager i. | F2 | 1 | ✅ Færdig |
| US04 | Som formand vil jeg have, at systemet automatisk tildeler et unikt medlemsnummer, så hvert medlem kan identificeres. | F3 | 1 | ✅ Færdig |
| US05 | Som formand vil jeg kunne se en liste over alle medlemmer, så jeg kan få overblik over klubbens medlemmer. | F4 | 5 | ✅ Færdig |
| US06 | Som kasserer vil jeg kunne se hvert medlems årlige kontingent, så jeg ved, hvor meget hvert medlem skal betale. | F5 | 5 | ✅ Færdig |
| US07 | Som kasserer vil jeg kunne se den samlede forventede kontingentindtægt, så jeg kan få overblik over klubbens forventede indtægter. | F6 | 7 | ✅ Færdig |
| US08 | Som kasserer vil jeg kunne registrere, at et medlem har betalt sit kontingent, så systemet kan holde styr på betalingerne. | F7 | 8 | ✅ Færdig |
| US09 | Som kasserer vil jeg kunne se en liste over medlemmer i restance, så jeg kan følge op på manglende betalinger. | F8 | 9 | ✅ Færdig |
| US10 | Som træner vil jeg kunne se junior- og seniorholdet hver for sig, så jeg kan få overblik over konkurrencesvømmerne. | F9 | 6 | ✅ Færdig |
| US11 | Som træner vil jeg kunne registrere en træningstid for en konkurrencesvømmer, så jeg kan følge svømmerens udvikling. | F10 | 10, 11 | ✅ Færdig |
| US12 | Som træner vil jeg kunne registrere en svømmers stævneresultat, så klubben kan holde styr på svømmerens konkurrenceresultater. | F11 | 12, 13 | ✅ Færdig |
| US13 | Som træner vil jeg kunne se en konkurrencesvømmers resultater, så jeg kan vurdere svømmerens præstationer. | F12 | 15 | ✅ Færdig |
| US14 | Som træner vil jeg kunne se top 5-svømmere inden for hver disciplin, så jeg kan udvælge de bedste svømmere til konkurrencer. | F13 | 14 | ✅ Færdig |
| US15 | Som bruger vil jeg have, at systemet automatisk gemmer og indlæser alle data, så klubbens oplysninger ikke går tabt, når programmet lukkes. | F14 | – | ✅ Færdig |

## Kendte begrænsninger

- Data gemmes, når man afslutter med menupunkt **0**. Lukkes programmet på anden måde (fx crash eller lukning af vinduet), gemmes ændringerne fra den kørsel ikke.
- Tider indtastes og vises i hundrededele af et sekund (fx `6532` = 1:05,32).
- Menuen springer fra 1 til 5, fordi numrene følger rækkefølgen, funktionerne blev lavet i.
