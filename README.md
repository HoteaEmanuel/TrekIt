# TrekIt
### Hotea Emanuel

## Descriere
TrekIt este o aplicație desktop care ajută pasionații de drumeții să își planifice și să își urmărească traseele montane.
Aplicația are ca scop oferirea unui jurnal personal de drumeție, având posibilitatea de a vedea statistici și a filtra traseele.
Motivație: Mulți drumeți își notează informațiile pentru trasee în mod manual sau în fisiere, fiind un lucru enervant uneori, aplicația centralizează toate aceste informații pentru o gestionare mai rapidă,vizuală și ușor de utilizat.


## Obiective
Aplicația are următoarele obiective:
* Gestionarea drumețiilor printr-o interfață grafică intuitivă.
* Posibilitatea de a adăuga drumeții, edita informațiile despre ele și de a le șterge
* Filtrarea și căutare unei călătorii după anumite criterii
* Vizualizarea statiscilor despre drumeții ( grafice a drumețiilor conform unor criterii)
* Organizarea informațiilor într-o bază de date relațională

## Arhitectura
** Versiune BETA

Clasele principale si relațiile dintre ele:

<img width="3240" height="1463" alt="UPGRADE_DIAGRAMA" src="https://github.com/user-attachments/assets/b04c6283-8c6d-45fc-93a3-b47d019d857b" />


* Clasa User
* Clasa Region:Reprezintă o regiune geografică ce conține mai multe trasee
* Clasa Trail
* Clasa Hike
* Clasa Difficulty
* Clasa Category
* Clasa Note: prin care userul adaugă notițe, text pentru o drumeție
* Clasa WeatherInfo: informații despre vreme
* Clasa Statistics: folosită pentru a extrage date statistice

Relatii:
* User → Hike one-to-many, agregare, un user poate avea mai multe drumeții
* Region → Trail	one-to-many, asociere, o regiune are mai multe trasee
* Trail → Hike	one-to-many, agregare, un traseu are mai multe drumeții
* Trail → Category	many-to-one, asociere, mai multe trasee pot aparține aceleiași categorii
* Trail → Difficulty many-to-one, asociere, mai multe trasee pot avea aceeasi dificultate
* Hike → Difficulty	many-to-one, asociere, mai multe drumeții pot avea aceeași dificultate, din punct de vedere personal
* Hike → Note one-to-many, compozitie, o drumeție poate avea mai multe notițe
* Hike → WeatherInfo one-to-one, compozitie, o drumeție are o singură dată meteo


Aplicația va folosi arhitectura de tip MVC pentru separarea datelor de interfață și logică
* Model: clasele care definesc entitățile aplicației (Hike, Trail, Region, Difficulty, Category, Image, Note, WeatherInfo..etc);
* View: interfața aplicației (desktop sau web), responsabilă de afișarea informațiilor și interacțiunea cu utilizatorul.
* Controller: clase care gestionează fluxul,logica aplicației şi interacțiunea între model și view.
* Service: logica de bussiness a aplicației
* Repository: interacțiunea cu baza de date


## Functionalitati/Exemple utilizare
* Adăugarea unei drumeții: Utilizatorul va putea să introducă o nouă drumeție cu nume, locație, dată, dificultate, durată, fotografii etc.
* Listarea unor mai multe drumeții după un criteriu
* Căutarea/filtrarea unei călătorii
* Editare/eliminarea unei drumeții: Utilizatorul va putea să modifice datele unui traseu sau chiar să șteargă drumeția
* Vizualizare statistici

