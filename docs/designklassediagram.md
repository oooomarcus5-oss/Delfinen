# Designklassediagram – Delfinen

Diagrammet viser det færdige program. GitHub tegner det automatisk ud fra Mermaid-koden nedenfor.

Programmet er delt i tre packages:

- **ui**: `Userinterface`. Det er den eneste klasse, der bruger `System.out` og `Scanner(System.in)`.
- **domainmodel**: `Controller`, medlemmerne, resultaterne og enums.
- **datasource**: `FileHandler`, som gemmer og indlæser CSV-filerne.

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args)$
    }

    namespace ui {
        class Userinterface {
            -Scanner scanner
            -Controller controller
            +start()
            -addMember()
            -showMember()
            -showTeams()
            -showExpectedIncome()
            -registerPayment()
            -showUnpaidMembers()
            -registerTrainingResult()
            -showTrainingResult()
            -registerCompetitionResult()
            -showCompetitionResults()
            -showSwimmerResults()
            -showTop5()
            -loadMembers()
            -saveMembers()
            -readInt(String prompt) int
        }
    }

    namespace domainmodel {
        class Controller {
            -MemberCollection collection
            -FileHandler filehandler
            -boolean changed
            +addMember(firstName, lastName, birthday, MembershipType, ActivityForm)
            +addCompetitiveMember(firstName, lastName, birthday, List~SwimDiscipline~)
            +getMembers() ArrayList~Member~
            +getUnpaidMembers() ArrayList~Member~
            +calculateExpectedIncome() double
            +registerPayment(int memberId) boolean
            +getJuniorMembers() ArrayList~CompetitiveMember~
            +getSeniorMembers() ArrayList~CompetitiveMember~
            +registerTrainingResult(int memberId, TrainingResult) boolean
            +getPersonalBest(int memberId, SwimDiscipline) Integer
            +registerCompetitionResult(int memberId, CompetitionResult)
            +getCompetitionResults(int memberId) List~CompetitionResult~
            +findCompetitiveMember(int memberId) CompetitiveMember
            +getTop5Juniors(SwimDiscipline) List~CompetitiveMember~
            +getTop5Seniors(SwimDiscipline) List~CompetitiveMember~
            +loadMembers() int
            +saveMembersIfChanged() boolean
            +getSkippedLineCount() int
        }

        class MemberCollection {
            -ArrayList~Member~ members
            +addMember(firstName, lastName, birthday, MembershipType, ActivityForm)
            +addMember(Member)
            +addCompetitiveMember(firstName, lastName, birthday, List~SwimDiscipline~)
            +getMembers() ArrayList~Member~
            +getMemberById(int) Member
            +getUnpaidMembers() ArrayList~Member~
            +getJuniorMembers() ArrayList~CompetitiveMember~
            +getSeniorMembers() ArrayList~CompetitiveMember~
            +calculateExpectedIncome() double
            +registerPayment(int memberId) boolean
            +getTopSwimmers(group, SwimDiscipline, int limit) List~CompetitiveMember~
        }

        class Member {
            -int nextId$
            -int memberId
            -String firstName
            -String lastName
            -LocalDate birthday
            -MembershipType membershipType
            -ActivityForm activityForm
            -boolean paid
            +getName() String
            +getMemberId() int
            +getAge(LocalDate) int
            +isJunior(LocalDate) boolean
            +isActive() boolean
            +isPaid() boolean
            +setPaid(boolean)
            +getAnnualFee() double
            +getInfo() String
        }

        class CompetitiveMember {
            -List~SwimDiscipline~ disciplines
            -List~TrainingResult~ trainingResults
            -List~CompetitionResult~ competitionResults
            +getDisciplines() List~SwimDiscipline~
            +addTrainingResult(TrainingResult) boolean
            +getPersonalBest(SwimDiscipline) Integer
            +getBestTrainingResult(SwimDiscipline) TrainingResult
            +addCompetitionResult(CompetitionResult)
            +getCompetitionResults() List~CompetitionResult~
            +getInfo() String
        }

        class TrainingResult {
            -LocalDate date
            -int time
            -SwimDiscipline discipline
        }

        class CompetitionResult {
            -String competitionName
            -LocalDate date
            -SwimDiscipline discipline
            -int placement
            -int time
        }

        class MembershipType {
            <<enumeration>>
            ACTIVE
            PASSIVE
        }

        class ActivityForm {
            <<enumeration>>
            EXERCISER
            COMPETITIVE
            NONE
        }

        class SwimDiscipline {
            <<enumeration>>
            BUTTERFLY
            CRAWL
            BACKSTROKE
            BREASTSTROKE
        }
    }

    namespace datasource {
        class FileHandler {
            -String fileName
            -int skippedLineCount
            +saveMembers(ArrayList~Member~)
            +loadMembers() ArrayList~Member~
            +saveTrainingResults(ArrayList~Member~)
            +loadTrainingResults(ArrayList~Member~)
            +saveCompetitionResults(ArrayList~Member~)
            +loadCompetitionResults(ArrayList~Member~)
            +getSkippedLineCount() int
        }
    }

    Main ..> Userinterface : starter
    Userinterface --> Controller
    Controller --> MemberCollection
    Controller --> FileHandler
    MemberCollection o-- "*" Member
    Member <|-- CompetitiveMember
    CompetitiveMember *-- "*" TrainingResult
    CompetitiveMember *-- "*" CompetitionResult
    Member --> MembershipType
    Member --> ActivityForm
    CompetitiveMember --> "1..*" SwimDiscipline
    TrainingResult --> SwimDiscipline
    CompetitionResult --> SwimDiscipline
    FileHandler ..> Member : gemmer / indlæser
```

## Kontingentregler (`Member.getAnnualFee()`)

| Medlem | Kontingent |
|---|---|
| Passiv | 500 kr. |
| Aktiv, under 18 år (junior) | 1000 kr. |
| Aktiv, 18–59 år (senior) | 1600 kr. |
| Aktiv, 60 år eller ældre | 1200 kr. (25 % rabat) |
