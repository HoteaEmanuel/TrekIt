# TrekIt
### Hotea Emanuel

## Descriere
TrekIt este o aplicație desktop care ajută pasionații de drumeții să își planifice și să își urmărească traseele montane.
Aplicația are ca scop oferirea unui jurnal personal de drumeție, având posibilitatea de a vedea statistici și a filtra traseele.
Motivație: Mulți drumeți își notează informațiile pentru trasee în mod manual sau în fisiere, fiind un lucru enervant uneori, aplicația centralizează toate aceste informații pentru o gestionare mai rapidă, vizuală și ușor de utilizat.


## Obiective
Aplicația are următoarele obiective:
* Gestionarea drumețiilor printr-o interfață grafică intuitivă.
* Posibilitatea de a adăuga drumeții, edita informațiile despre ele și de a le șterge
* Filtrarea și căutare unei călătorii după anumite criterii
* Creeze drumeții dintr-o listă de trasee
* Crearea de notițe pentru drumeții
* Vizualizarea statiscilor despre drumeții ( grafice a drumețiilor conform unor criterii)
* Organizarea informațiilor într-o bază de date relațională
* Mod administrator care editeaza traseele existente

## Arhitectura

Clasele principale si relațiile dintre ele:

<img width="3140" height="1062" alt="Diagrama_Java" src="https://github.com/user-attachments/assets/64d68bef-827a-4da0-8d44-6481947f63c6" />


* Clasa User
* Clasa Region:Reprezintă o regiune geografică ce conține mai multe trasee
* Clasa Trail
* Clasa Hike
* Clasa Difficulty
* Clasa Category
* Clasa Note: prin care userul adaugă notițe, text pentru o drumeție
Relatii:
* User → Hike one-to-many, agregare, un user poate avea mai multe drumeții
* Region → Trail	one-to-many, asociere, o regiune are mai multe trasee
* Trail → Hike	one-to-many, agregare, un traseu are mai multe drumeții
* Trail → Category	many-to-one, asociere, mai multe trasee pot aparține aceleiași categorii
* Trail → Difficulty many-to-one, asociere, mai multe trasee pot avea aceeasi dificultate
* Hike → Difficulty	many-to-one, asociere, mai multe drumeții pot avea aceeași dificultate, din punct de vedere personal
* Hike → Note one-to-many, compozitie, o drumeție poate avea mai multe notițe


Aplicația va folosi arhitectura de tip MVC pentru separarea datelor de interfață și logică
* Model: clasele care definesc entitățile aplicației (Hike, Trail, Region, Difficulty, Note, User);
* View: interfața aplicației (desktop sau web), responsabilă de afișarea informațiilor și interacțiunea cu utilizatorul.
* Controller: clase care gestionează fluxul, modifică UI-ul şi interacțiunea între model și view.
* Service: logica de business a aplicației
* Repository: interacțiunea cu baza de date


## Functionalitati/Exemple utilizare
* Adăugarea unei drumeții: Utilizatorul va putea să introducă o nouă drumeție cu nume, locație, dată, dificultate, durată, fotografii
* Listarea unor mai multe drumeții după un criteriu
* Căutarea/filtrarea unei călătorii
* Editare/eliminarea unei drumeții: Utilizatorul va putea să modifice datele unui traseu sau să șteargă drumeția
* Creare de drumeții din trasee existente
* Adăugare de notițe
* Vizualizare statistici
* Mod administrator care editeaza traseele existente

