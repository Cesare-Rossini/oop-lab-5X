# Esercizio con Git, in locale

Per ogni passo,
si annoti in questo file il comando utilizzato ed il suo output,
per confrontarlo con le soluzioni.

### Si crei una nuova directory
mkdir testDir
cd testDir

### Si inizializzi un repository Git dentro la cartella suddetta.
git init

### Si osservi lo stato del repository
git status

### Si scriva un file `HelloWorld.java` contenente un `main` con una stampa a video e si osservi il contenuto del repository
nano HelloWorld.java
    --> [contenuto file]

### Si aggiunga `HelloWorld.java` allo stage, e si osservi lo stato del repository
git add HelloWorld.java
git status

### Si crei il primo commit, con messaggio ragionevole. Se necessario, si configuri nome utente ed email di git usando i dati dell'account istituzionale.
git commit -m "First commit"

### Si compili il file Java e si verifichi lo stato del repository
javac HelloWorld.java

### Si noti che c'è un file rigenerabile (`HelloWorld.class`). Si costruisca una lista di file ignorati che ignori tutti i file con estensione `.class`
nano .gitignore
    --> *.class

### Si osservi lo stato del repository
git status

### Si crei un nuovo commit che tracci il la ignore list, aggiungendo allo stage i file necessari. Si osservi sempre lo stato del repository dopo l'esecuzione di un comando
git add .gitignore

### Si gestiscano i caratteri di fine linea in modo appropriato, creando un file `.gitattributes`
nano .gitattributes
    --> [gestione dei fine riga]

### Si osservi la storia del repository usando `git log --all --graph`
git log --all --graph

### Da questo punto in poi, prima e dopo ogni comando, ci si assicuri di osservare lo stato del repository con `git status`

### Si crei un file Mistake.java, con contenuto arbitrario, lo si aggiunga al tracker, e si faccia un commit
touch Mistake.java
git add Mistake.java
git status
git commit -m "added file"

### Si rinomini `Mistake.java` in `ToDelete.java`, e si faccia un commit che registra la modifica
git mv Mistake.java ToDelete.java
git status
git commit -m "Changed a file's name"

### Si elimini `ToDelete.java` e si registri la modifica in un commit
git rm -f ToDelete.java
git status
git commit -m "Removed a file"

### Si osservi la storia del repository e si identifichi il commit dove è stato creato `Mistake.java`. Per una visione compatta, si usi l'opzione `--oneline`
git log --all --graph --oneline

### Si ripristini Mistake.java dal commit identificato al passo precedente
git checkout HEAD~2
git restore Mistake.java

### Si rimuova il file ripristinato e si ripulisca lo stage
git rm -f Mistake.java
git add .

### Si torni al commit precedente a quello in cui `Mistake.java` è stato creato. Si utilizzi la storia del repository se utile.
git checkout HEAD~1

### Si crei un nuovo branch di nome `experiment` e si agganci la `HEAD` al nuovo branch
git checkout -b experiment

### Si crei un file README.md con contenuto a piacere, e si faccia un commit che lo includa
touch README.md

### Si torni sul branch master e si elenchino i branch disponibili
git checkout master
git branch

### Si unisca il branch experiment al branch master (si faccia un merge in cui experiment viene messo dentro master, e non viceversa)
git merge experiment

### Si osservi la storia del repository
git log --all --graph