# TransitTrouble

A játék egy 2 dimenziós felülnézetes térképen játszódik, amelyen városok, ipari létesítmények, az ezeket összekötő úthálózat és terepi objektumok találhatóak. A játékos utakat építhet, megállókat helyezhet el az úthálózaton, közúti járműveket vásárolhat útvonalakat definiál és ezek segítségével árukat és/vagy utasokat szállíthat. A játék valós időben fut, de az idő múlása gyorsítható.

## Közreműködők

Fejlesztők: Bokodi Lili, Deli Márk Richárd, Sulyok Dávid

## Játékszabály

Ez a játék egy valós idejű gazdasági és közlekedési szimuláció, amelyben a játékos egy saját szállítmányozási hálózatot épít ki és irányít.

A játék során a játékos utakat építhet az üres mezőkre, meghatározott költség ellenében, valamint megállókat helyezhet el az úthálózat mentén, az utak felett vagy jobbra, városok és ipari létesítmények közelében. A megállók egy mezőt foglalnak el. A járművek és útvonalak létrehozása egyszerűen történik: a játékos két megállóra kattint – először a kezdőpontra, majd a végpontra –, majd az Enter billentyű lenyomásával létrehozza a járművet és hozzárendeli az útvonalhoz. A játékos közúti járműveket vásárolhat, amelyek kizárólag a kiépített úthálózaton közlekednek, és előre meghatározott, körút jellegű útvonalakon szállítanak árut és utasokat. A járművek automatikusan ismétlik az útvonalukat.

A játék lehetőséget biztosít arra is, hogy a játékos a már létrehozott járművekre rákattintva azokat eladja, így visszakapva azok egy részének vagy teljes értékének pénzbeli ellenértékét.

A térképen városok és ipari létesítmények találhatók, amelyek fix helyzetűek, és nem mozgathatók. Ezek területére nem lehet építkezni, azonban szélükhöz utak és megállók csatlakoztathatók. Az ipari létesítmények különböző nyersanyagokat és termékeket állítanak elő, illetve használnak fel. Egyes üzemek termékei más üzemek alapanyagaiként szolgálnak, így több egymásra épülő termelési lánc is kialakítható. A városok utasokat és késztermékeket igényelnek.

Az üzemek termelékenysége, valamint a városok utazási és fogyasztási igénye időben folyamatosan változik, fokozatos növekedéssel vagy csökkenéssel. A játékos bevételt szerez a sikeresen teljesített szállítások után, ugyanakkor költségei keletkeznek az útépítésből, a járművek vásárlásából és fenntartásából. A játék adott kezdőtőkével indul, és amennyiben a játékos pénze negatívvá válik, csődbe megy, és a játék véget ér.

A játék valós időben fut, de az idő múlása szabályozható: a játék szüneteltethető, illetve normál, gyorsított (például kétszeres), és jelentősen gyorsított (például négyszeres) sebességen is futtatható.

A térkép különböző tereptípusokat tartalmaz. Az üres mezőkön fák jelenhetnek meg, amelyek száma idővel növekedhet, sőt sűrűbb erdők esetén a szomszédos mezőkön is új fák nőhetnek. Erdős területeken is lehet utat építeni, de ez magasabb költséggel jár. A térképen vízfelületek is találhatók, amelyek tavakat és folyókat alkotnak. Ezek áthidalására legalább háromféle híd áll rendelkezésre, amelyek eltérő költséggel, maximális hosszúsággal és sebességkorlátozással rendelkeznek.

A forgalom alapértelmezés szerint az „elsőként érkező halad át” elven működik a kereszteződésekben. A játékos azonban közlekedési lámpákat is telepíthet a három- vagy négyágú csomópontokba, amelyek időzítése testre szabható.

A játékpálya nagyobb, mint az egyszerre látható terület, ezért a játékos vízszintesen és függőlegesen is görgetheti a térképet. A tájékozódást egy navigálható minimap segíti, amelyen kattintva a fő nézet az adott területre ugrik, és egy jelölés mutatja az aktuálisan megjelenített részt.

A játék célja egy hatékony és jövedelmező szállítási hálózat kiépítése és fenntartása, miközben a játékos alkalmazkodik a folyamatosan változó gazdasági környezethez.

További játékkal kapcsolatos információk a játék [Wiki](https://szofttech.inf.elte.hu/szofttech-c-2026/group-01/transit-trouble/-/wikis/home) oldalán találhatók.

## Bemutató videó

A játékhoz készült egy komplexebb játékmenetet bemutató videó, amely az alábbi linken érhető el YouTube-on.

https://youtu.be/MV_hu9BTggQ

A videó során a legnagyobb elérhető pálya kerül kiválasztásra, hogy minél több játékelem és funkció bemutatható legyen. A bemutató tartalmazza az útépítést, megállók elhelyezését, járművek vásárlását és útvonalak létrehozását, valamint az áruk és utasok szállításának működését.

A videó továbbá bemutatja:
- az út és hídépítési lehetőségeket,
- a forgalom működését kereszteződésekben,
- az idő gyorsítását,
- valamint a minimap és a kamera navigáció használatát.

A játékmenet során látható a gazdasági rendszer működése, a bevételek és kiadások változása, illetve a hálózat fokozatos bővítése is.


## License

Ez a projekt MIT license alatt áll. Részletekért lásd a LICENSE fájlt.