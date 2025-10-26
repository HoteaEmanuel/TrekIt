# TrekIt
### Hotea Emanuel

## Descriere
TrekIt este o aplicație desktop care ajută pasionații de drumeții să își planifice, urmărească și să își urmărească traseele montane.
Aplicația are ca scop oferirea unui jurnal personal de drumeție, având posibilitatea de a vedea statistici și a filtra traseele.
Motivație: Mulți drumeți își notează informațiile pentru trasee în mod manual sau în fisiere, fiind un lucru enervant uneori, aplicația centralizează toate aceste informații pentru o gestionare mai rapidă,vizuală și usor de utilizat.


## Obiective
Aplicația are următoarele obiective:
* Gestionarea drumețiilor printr-o interfață grafică intuitivă.
* Posibilitatea de a adăuga drumeții, edita informațiile despre ele și de a le șterge
* Filtrarea și căutare unei călătorii după anumite criterii
* Vizualizarea statiscilor despre drumeții (număr kilometrii per drumetie, număr drumeții per dificultate..)
* Organizarea informațiilor într-o bază de date relațională

## Arhitectura
Clasele principale si relațiile dintre ele:

<img width="1858" height="1806" alt="UML" src="https://github.com/user-attachments/assets/99caabe3-3a5d-481a-9a54-17835345e111" />

* Clasa Region:Reprezintă o regiune geografică ce conține mai multe trasee
* Clasa Trail
* Clasa Hike
* Clasa Difficulty
* Clasa Category
* Clasa Record: pentru entități care conțin date temporale
* Clasa Note: prin care userul adaugă notițe, text pentru o drumeție
* Clasa WeatherInfo: informații despre vreme
* Clasa Statistics: folosită pentru a extrage date statistice

Relatii:
* Region → Trail	one-to-many, agregare, o regiune are mai multe trasee
* Trail → Hike	one-to-many, agregare, un traseu are mai multe drumeții
* Trail → Category	many-to-one, asociere, mai multe trasee pot aparține aceleiași categorii
* Trail → Difficulty many-to-one, asociere, mai multe trasee pot avea aceeasi dificultate
* Hike → Difficulty	many-to-one, asociere, mai multe drumeții pot avea aceeași dificultate, din punct de vedere personal
* Hike → Note one-to-many, compozitie, o drumeție poate avea mai multe notițe
* Hike → WeatherInfo one-to-one, compozitie, o drumeție are o singură dată meteo
* Record → Note, WeatherInfo, mostenire

<img width="981" height="612" alt="image" src="https://github.com/user-attachments/assets/44159f13-a48f-43bb-8752-ffb89002efca" />
Tabelele din baza de date şi relaţiile între ele

Aplicația va folosi arhitectura de tip MVC pentru separarea datelor de interfață și logică
* Model: clasele care definesc entitățile aplicației (Hike, Trail, Region, Difficulty, Category, Image, UserNote, WeatherInfo..etc);
* View: interfața aplicației (desktop sau web), responsabilă de afișarea informațiilor și interacțiunea cu utilizatorul.
* Controller: clase care gestionează fluxul,logica aplicației şi interacțiunea între model și view.


## Functionalitati/Exemple utilizare
* Adăugarea unei drumeții: Utilizatorul va putea să introducă o nouă drumeție cu nume, locație, dată, dificultate, durată, fotografii etc.
* Listarea unor mai multe drumeții după un criteriu
* Căutarea/filtrarea unei călătorii
* Editare/eliminarea unei drumeții: Utilizatorul va putea să modifice datele unui traseu sau chiar să șteargă drumeția
* Vizualizare statistici

