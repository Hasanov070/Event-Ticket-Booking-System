# TicketBook — Event Ticket Booking System

**System Design & Learning Guide**  
**Texnologiyalar:** Java 21, Spring Boot, Maven, Spring MVC, PostgreSQL (sonrakı mərhələ)  
**Dizayn:** v0.1 — ilkin plan, müzakirə üçün

## Məqsəd

TicketBook tədbirlər üçün oturacaqların seçilməsi, rezervasiyası və bilet satışının idarə olunması sistemidir. Əvvəlki Python TicketRace layihəsinin biznes ideyasını saxlayaraq daha sadə Java/Spring Boot monolit tətbiqi quracağıq. Layihəni mərhələlərlə inkişaf etdirəcəyik; bütün diagramlar hazır implementasiyanı deyil, planlaşdırılan dizaynı göstərir.

Hazırkı vəziyyət: Maven layihəsi yaradılıb, Spring Web MVC əlavə edilib və Embedded Tomcat 8080 portunda uğurla başladılıb. Database, security və booking funksionallığı hələ yazılmayıb.

## 1. Use Case Diagram

![Use Case Diagram](diagrams/01-use-case.svg)

İki əsas rol var: **Customer** tədbirlərə baxır, boş oturacaq seçir, rezervasiya edir və bilet alır. **Admin** tədbir yaradır, oturacaqları idarə edir, tədbiri yayımlayır və rezervasiyaları izləyir. Authentication və authorization sonrakı mərhələdə əlavə ediləcək. Admin hesabı açıq müştəri qeydiyyatı ilə verilməməlidir.

## 2. System Architecture

![System Architecture](diagrams/02-architecture.svg)

Layered Monolithic Architecture seçirik. İlk mərhələdə bir Spring Boot tətbiqi daxilində bütün hissələr işləyəcək.

| Qat | Vəzifə |
|---|---|
| Embedded Tomcat | HTTP sorğularını qəbul edir. |
| Controller | HTTP sorğusunu uyğun metoda yönləndirir, cavabı qaytarır. |
| Service | Biznes qaydalarını yoxlayır, əməliyyatları idarə edir. |
| Repository | Məlumatı saxlayır və əldə edir. |
| Spring Data JPA / Hibernate | Sonrakı mərhələdə Java obyektləri ilə database arasındakı əlaqəni təmin edir. |
| PostgreSQL | Məlumatları daimi saxlayır. |
| Spring Security | Sonrakı mərhələdə istifadəçinin kimliyini və icazələrini yoxlayır. |

İlk implementasiyada Repository daxilində `LinkedHashMap` istifadə edəcəyik. Proqram bağlananda məlumatlar itəcək. PostgreSQL və JPA əlavə etdikdə bu hissəni dəyişəcəyik. RabbitMQ, Saga, CockroachDB replication və microservices ilk versiyada lazım deyil.

## 3. ER Diagram — Database Design

![Entity Relationship Diagram](diagrams/03-erd.svg)

| Entity | Məqsəd |
|---|---|
| Event | Tədbirin adı, tarixi, məkanı, tutumu və statusu. |
| Seat | Bir tədbirə aid oturacaq, qiymət və status. |
| User | Müştəri və administrator məlumatları. |
| Booking | Müştərinin oturacağı rezervasiya etməsi, statusu və son ödəniş vaxtı. |
| Payment | Sadələşdirilmiş modeldə uğurlu ödəniş qeydi. |
| Ticket | Təsdiqlənmiş rezervasiyadan yaranan elektron bilet. |

### Cardinality — 1, N və 0..1 nədir?

- **1:** dəqiq bir əlaqəli məlumat.
- **0..N:** sıfır və ya çoxlu əlaqəli məlumat.
- **0..1:** sıfır və ya maksimum bir əlaqəli məlumat.
- **PK (Primary Key):** cədvəldəki məlumatı unikal müəyyən edən açar.
- **FK (Foreign Key):** digər cədvəldəki məlumatla əlaqə yaradan açar.

| Əlaqə | İzah |
|---|---|
| Event 1 — 0..N Seat | Bir tədbirin çoxlu oturacağı ola bilər; hər oturacaq bir tədbirə aiddir. |
| User 1 — 0..N Booking | Bir istifadəçinin çoxlu rezervasiyası ola bilər; hər rezervasiya bir istifadəçiyə aiddir. |
| Seat 1 — 0..N Booking | Eyni oturacaq fərqli vaxtlarda bir neçə rezervasiyaya malik ola bilər. |
| Booking 1 — 0..1 Payment | İlkin modeldə rezervasiyaya maksimum bir uğurlu ödəniş qeydi aiddir. |
| Booking 1 — 0..1 Ticket | Ödənişdən əvvəl bilet yoxdur; təsdiqdən sonra maksimum bir bilet yaranır. |

**Vacib nümunə:** Formula 1 və konsert tədbirinin hər ikisində `A-17` adlı oturacaq ola bilər. Buna görə `(event_id, seat_number)` birlikdə unikal olmalıdır. `seat_number` bütün database üzrə unikal olmamalıdır.

Payment və Ticket cədvəlləri burada ilkin olaraq yalnız açarları ilə göstərilib; ödəniş məbləği, bilet kodu və digər field-lər öz mərhələsində müəyyən ediləcək. Bir Booking bir Seat üçündür. Sonradan çoxlu oturacaq rezervasiyası əlavə oluna bilər.

## 4. UML Class Diagram — Event Management

![UML Class Diagram](diagrams/04-class-diagram.svg)

Bu diagram **ilk implementasiya** üçündür, bütün gələcək class-ların siyahısı deyil.

`EventController` → `EventService` → `EventRepository` → `Event`

Spring Controller, Service və Repository obyektlərini Bean kimi idarə edəcək. Constructor Injection vasitəsilə dependency-lər ötürüləcək. `Event` məlumatları təmsil edən adi Java class-ıdır; ona `@Component` lazım deyil. JPA mərhələsində `@Entity` anlayışını öyrənəcəyik.

`-` işarəsi private field-i, `+` public metodu göstərir. Metodların dəqiq parametrləri və return type-ları implementasiya zamanı müəyyən ediləcək.

### Event modulunun ilkin REST API-si (təklif)

| HTTP method | Endpoint | Məqsəd |
|---|---|---|
| POST | `/api/events` | Yeni tədbir yaratmaq |
| GET | `/api/events` | Tədbirləri göstərmək |
| GET | `/api/events/{id}` | ID ilə tədbiri tapmaq |
| PUT | `/api/events/{id}` | Tədbiri yeniləmək |
| DELETE | `/api/events/{id}` | İlkin mərhələdə tədbiri silmək |

Rezervasiyası və satış tarixçəsi olan tədbirin silinməsi gələcək mərhələdə məhdudlaşdırılacaq; ləğvetmə ayrıca biznes qaydasıdır.

## 5. Sequence Diagram — Seat Reservation

![Sequence Diagram](diagrams/05-sequence.svg)

1. Customer `POST /api/bookings` HTTP sorğusu göndərir.
2. BookingController sorğunu BookingService-ə ötürür.
3. BookingService tədbirin yayımlandığını və oturacağın boş olduğunu yoxlayır.
4. Seat `HELD` olur və Booking `PENDING` statusunda yaradılır.
5. Əməliyyat uğurla tamamlanır və `201 Created` cavabı qaytarılır.
6. Oturacaq əlçatan deyilsə, `409 Conflict` cavabı verilir.

**Double Booking Prevention:** sadəcə `AVAILABLE` statusunu oxumaq eyni anda gələn iki sorğu üçün kifayət deyil. PostgreSQL mərhələsində transaction və locking/conditional update ilə status dəyişikliyini və Booking yaradılmasını atomik şəkildə həyata keçirməyi öyrənəcəyik. Bu diagram həmin hədəf axını göstərir; təhlükəsiz paralel rezervasiya hələ implementasiya edilməyib.

## 6. State Diagrams — Status Management

### 6.1 EventStatus

![Event State Diagram](diagrams/06-event-state.svg)

`DRAFT` — tədbir yaradılıb, satışa açılmayıb. `PUBLISHED` — satışa açılıb. `COMPLETED` — başa çatıb. `CANCELLED` — ləğv edilib. Satılmış biletləri olan tədbirin ləğvi və geri ödəniş qaydaları sonradan planlaşdırılacaq.

### 6.2 SeatStatus

![Seat State Diagram](diagrams/07-seat-state.svg)

`AVAILABLE` — boş oturacaq; `HELD` — müvəqqəti rezervasiya olunub; `SOLD` — satılıb. Pending rezervasiya ləğv olunarsa və ya vaxtı bitərsə, oturacaq yenidən `AVAILABLE` olur.

### 6.3 BookingStatus

![Booking State Diagram](diagrams/08-booking-state.svg)

BookingStatus istifadəçinin rezervasiyasının vəziyyətidir, oturacağın vəziyyəti deyil.

| BookingStatus | İzah |
|---|---|
| PENDING | Oturacaq saxlanılır, ödəniş gözlənilir. |
| CONFIRMED | Ödəniş uğurludur və bilet yaradılır. |
| CANCELLED | Pending rezervasiya istifadəçi tərəfindən ləğv edilib. |
| EXPIRED | Ödəniş üçün verilən vaxt bitib. |

| Əməliyyat | SeatStatus | BookingStatus | Ticket |
|---|---|---|---|
| Hələ rezervasiya yoxdur | AVAILABLE | — | Yoxdur |
| Rezervasiya yaradıldı | HELD | PENDING | Yoxdur |
| Ödəniş uğurludur | SOLD | CONFIRMED | Var |
| Pending rezervasiya ləğv edildi | AVAILABLE | CANCELLED | Yoxdur |
| Rezervasiya müddəti bitdi | AVAILABLE | EXPIRED | Yoxdur |

Məsələn, eyni Seat ID=17 üçün üç ayrı Booking tarixçədə saxlanıla bilər:

| Booking ID | User ID | Seat ID | Status |
|---|---|---|---|
| 1 | 101 | 17 | EXPIRED |
| 2 | 102 | 17 | CANCELLED |
| 3 | 103 | 17 | CONFIRMED |

Bu, Seat → Booking əlaqəsinin niyə One-to-Many olduğunu göstərir. Eyni anda isə bir oturacaq üçün yalnız bir aktiv rezervasiyaya və ya təsdiqlənmiş satışa icazə verilir.

## 7. Business Flow — Tam bilet alma prosesi

![Business Flow](diagrams/09-business-flow.svg)

Admin əvvəlcə tədbiri yaradır və oturacaqları əlavə edir. Tədbir satışa açıldıqdan sonra müştəri A-17 oturacağını seçir. Sistem onu müvəqqəti saxlayır. Ödəniş vaxtında tamamlanarsa, rezervasiya təsdiqlənir və elektron bilet yaranır. Əks halda, pending rezervasiya ləğv edilir və ya müddəti bitdikdə oturacaq boşaldılır. İlk versiyada real ödəniş deyil, mock payment istifadə olunacaq. Rezervasiya müddətini (məsələn, 5 dəqiqə) həmin mərhələdə dəqiq müəyyən edəcəyik.

## 8. Development Roadmap

- [x] **Project Initialization:** Java 21, Maven, Spring Boot, Tomcat 8080.
- [ ] **System Design:** diagramları müzakirə etmək və biznes qaydalarını razılaşdırmaq.
- [ ] **Event Management:** Event, EventStatus, Repository, Service, Controller; in-memory storage və REST API.
- [ ] **Database Integration:** PostgreSQL, Spring Data JPA, Hibernate, Flyway.
- [ ] **Seat Management:** Event–Seat əlaqəsi, unikal oturacaq nömrəsi və qiymət.
- [ ] **Booking Management:** rezervasiya, ləğvetmə, DTO, validation və exception handling.
- [ ] **Safe Booking:** transaction, locking və double booking prevention.
- [ ] **User & Security:** authentication, authorization, CUSTOMER və ADMIN rolları.
- [ ] **Expiration:** vaxtı bitən rezervasiyaların azad edilməsi, scheduled tasks.
- [ ] **Payment & Ticket:** mock payment, confirmation, elektron bilet, idempotency.
- [ ] **Testing & Deployment:** JUnit, Mockito, integration tests, OpenAPI, Docker.

Hər mərhələdə testlər və GitHub commit-ləri hazırlayacağıq. Məqsəd hazır kodu kopyalamaq deyil, biznes tələblərini başa düşüb Java/Spring Boot ilə özümüz implementasiya etməkdir.

## 9. Diagram faylları

Bütün SVG faylları `diagrams/` qovluğundadır. Bu sənədi və qovluğu eyni yerdə saxladıqda GitHub və IntelliJ Markdown preview diagramları göstərə bilər. SVG-lər ayrıca browser-də də açıla bilər.

**Qeyd:** bu sənəd əvvəlki müzakirəmizin ilkin dizaynını sənədləşdirir. Təhlükəsizlik, ödəniş uğursuzluğu və geri ödəniş kimi geniş ssenarilər hələ yekunlaşdırılmayıb. Diagramlarda 1:N əlaqələri optional tərəfi daha dəqiq göstərmək üçün 1:0..N kimi işarələnib.
