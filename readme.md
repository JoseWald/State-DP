Ce projet simule un distributeur automatique de boissons (vending machine) qui utilise le State Design Pattern pour gérer ses différents états de fonctionnement :

NoCoinState : état initial quand aucune pièce n'a été insérée

HasCoinState : quand une pièce a été insérée

SoldState : quand une boisson a été sélectionnée

SoldOutState : quand le distributeur est vide

-----------------------------------------------------
Nous avons choisi le patron Observer car il répond parfaitement à un besoin fréquent dans les systèmes interactifs : réagir automatiquement à des changements d’état sans créer de dépendances directes entre les composants.

Dans notre cas, plusieurs éléments doivent être informés lorsqu’un événement survient (ex : le joueur perd de la vie, active un power-up, ou entre dans un état “étourdi”). Plutôt que de coder des appels directs entre les objets, le patron Observer permet de découpler les sources d’événements (sujets) des récepteurs (observateurs). Cela rend le système plus flexible, plus modulaire et plus facile à maintenir.

Nous avons préféré ce patron à d’autres pour les raisons suivantes :

Contrairement au patron Strategy, qui sert à choisir dynamiquement un comportement, Observer ne modifie pas le comportement mais notifie plusieurs objets en parallèle.

Contrairement au patron Command, qui encapsule des actions pour les exécuter plus tard ou les annuler, Observer est plus adapté à une diffusion immédiate d’informations.

Contrairement au patron State, qui gère les transitions internes d’un objet, Observer est utile quand plusieurs objets doivent réagir à un changement externe.

En résumé, le patron Observer s’est imposé comme la solution la plus naturelle pour gérer la communication entre objets dans un système réactif, tout en gardant une architecture propre et évolutive.# State-Design-pattern
