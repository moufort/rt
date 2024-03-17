# Ingredient

## API Ingredients

|       |       |       |       |       |
|---    |---   |---   |---    |---   |
|    **URI**   |    **Opération**    |   **MIME**    |   **Requête**    |   **Réponse**    |
|   /ingredients    |   GET    |   json    |       |    liste des ingrédients (l1)   |
|   /ingredients/{id}      |    GET   |   json    |       |    un ingrédient (l1) ou 404   |
|   /ingredients/{id}/{detail}    |   GET    |   json    |       |   le détail de l'ingrédient ou 404    |
|   /ingredients    |   POST    |   json    |   Ingrédient (l2)    |   Nouvel ingrédient (l1)   |
|   /ingredients/{id}    |   DELETE    |   json    |       |   Ancien ingrédient (l1)    |
|   /ingredients/{id}    |   PUT    |   json    |   Ingrédient (l2)    |   Ingrédient modifié (l1)    |
|   /ingredients/{id}/{detail}    |   PATCH    |   json    |   Ingrédient (l3)    |    Ingrédient modifié (l1)   |

## Corps des requêtes

### l1

Un ingrédient comporte un identifiant, un nom, et un prix. Sa représentation JSON (l1) est la suivante :

> {  
    "id": "1",  
    "nom": "mozzarella" ,
    "prix": 5  
}  

### l2

Lors de la création de l'ingrédient, on ne met pas d'identifiant, qui est générer aléatoirement.
Lors de la modificaion d'un ingrédient, on conserve aussi son ancien identifiant. Sa représentation JSON (l2) est la suivante :

> {  
    "nom": "mozzarella" ,
    "prix": 5   
}  

### l3

Lors de la modification d'une partie d'un ingrédient, on ne met uniquement la colonne qui doit être modifié. Sa représentation JSON (l3) est la suivante :

> {    
    "nom": "mozzarella"  
}  

## Exemples

<details>

<summary>Lister tous les ingrédients connus dans la base de données</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients

Réponse du serveur

> [  
    {  
        "id": "1",  
        "name": "mozzarella",  
        "prix": 5  
    },  
    {  
        "id": "2",  
        "name": "jambon",  
        "prix": 4  
    }  
]  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |

</details>

<details>

<summary>Récupérer les détails d'un ingrédient</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1

Réponse du serveur

> {  
    "id": "1",  
    "name": "mozzarella",  
    "prix": 5  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   L'ingrédient n'existe pas    | 

</details>

<details>

<summary>Récupérer le nom d'un ingrédient</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1/name

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1/name

Réponse du serveur

> {  
    "name": "mozzarella"  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   L'ingrédient n'existe pas    | 

</details>

<details>

<summary>Ajouter un ingrédient</summary>  

> POST /localhost:8080/sae_rest_h_dorny_moutte/ingredients

Requête vers le serveur

> POST /localhost:8080/sae_rest_h_dorny_moutte/ingredients  
{    
    "name": "Parmesan",  
    "prix": 4  
}  

Réponse du serveur

> {    
    "id": 3,  
    "name": "Parmesan",  
    "prix": 4  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |

</details>

<details>

<summary>Supprimer un ingrédient</summary>  

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1

Requête vers le serveur

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1

Réponse du serveur

> {  
    "id": "1",  
    "name": "mozzarella",  
    "prix": 5  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   L'ingrédient n'existe pas    |

</details>

<details>

<summary>Modifier un ingrédient</summary>  

> PUT /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1

Requête vers le serveur

> PUT /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1  
{    
    "name": "Parmesan",  
    "prix": 8  
}  

Réponse du serveur

> {  
    "id": "1",  
    "name": "Parmesan",  
    "prix": 8  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   L'ingrédient n'existe pas    | 

</details>

<details>

<summary>Modifier le nom d'un ingredient</summary>  

> PATCH /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1/name

Requête vers le serveur

> PATCH /localhost:8080/sae_rest_h_dorny_moutte/ingredients  
{    
    "name": "Parmesan",  
}  

Réponse du serveur

> {  
    "id": "1",  
    "name": "Parmesan",  
    "prix": 5  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   L'ingrédient n'existe pas    |

</details>

# Pizza

## API Pizzas

|       |       |       |       |       |
|---    |---   |---   |---    |---   |
|    **URI**   |    **Opération**    |   **MIME**    |   **Requête**    |   **Réponse**    |
|   /pizzas    |   GET    |   json    |       |    liste des pizzas (l1)   |
|   /pizzas/{id}      |    GET   |   json    |       |    une pizza (l1) ou 404   |
|   /pizzas/{id}/{detail}    |   GET    |   json    |       |   le détail de la pizza ou 404    |
|   /pizzas    |   POST    |   json    |   pizza (l2)    |   Nouvelle pizza (l1)   |
|   /pizzas/{id}    |   DELETE    |   json    |       |   Ancienne pizza (l1)    |
|   /pizzas/{id}    |   PUT    |   json    |   pizza (l2)    |   pizza modifiée (l1)    |
|   /pizzas/{id}/{detail}    |   PATCH    |   json    |   pizza (l3)    |    pizza modifiéee (l1)   |
|   /pizzas/{id}/      |    POST   |   json    |   un ingredient (l4)    |    une pizza (l1) ou 404   |
|   /pizzas/{id}/{id}      |    DELETE   |   json    |       |    une pizza (l1) ou 404   |

## Corps des requêtes

### l1

Une pizza comporte un identifiant, un nom, une pate, un prix et des ingredients. Sa représentation JSON (l1) est la suivante :

> {  
    "id": 1,  
    "nom": "Chèvre miel",  
    "pate": "fines",  
    "prix": 11,  
    "ingredients": [  
    {  
        "id": 5,  
        "name": "Chèvre",  
        "prix": 4  
      },  
      {    
        "id": 6,    
        "name": "Miel",  
        "prix": 5  
      }  
    ]    
  }  

### l2

Lors de la création d'une pizza, on ne met pas d'identifiant, qui est générer aléatoirement.
Le prix est optionnelle, car il peut être calculer.
Lors de la modificaion d'une pizza, on conserve aussi son ancien identifiant. Sa représentation JSON (l2) est la suivante :

> {  
    "nom": "Chèvre miel",  
    "pate": "fines",  
    "prix": 11,  
    "ingredients": [  
      {  
        "id": 5,  
        "name": "Chèvre",  
        "prix": 4  
      },  
      {  
        "id": 6,  
        "name": "Miel",  
        "prix": 5  
      }  
    ]  
  }   

### l3  

Lors de la modification d'une partie d'un ingrédient, on ne met uniquement la colonne qui doit être modifié. Sa représentation JSON (l3) est la suivante :

> {    
    "nom": "4 Fromages"  
}  

### l4  

Lors d'un ajout d'un ingrédient, on ne met pas les informations de la pizza, juste l'identifiant suff. Sa représentation JSON (l4) est la suivante :

> {  
    "id": 6  
}  

## Exemples  

<details>

<summary>  Lister tous les pizzas connus dans la base de données</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/pizzas

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/pizzas

Réponse du serveur

> [  
  {  
    "id": 1,  
    "nom": "Chèvre miel",  
    "pate": "fines",  
    "prix": 11,  
    "ingredients": [  
      {  
        "id": 5,  
        "name": "Chèvre",  
        "prix": 4  
      },  
      {  
        "id": 6,  
        "name": "Miel",  
        "prix": 5  
      }  
    ]  
  },  
  {  
    "id": 2,  
    "nom": "Ananas",  
    "pate": "fines",  
    "prix": 3,  
    "ingredients": [  
      {  
        "id": 7,  
        "name": "Ananas",  
        "prix": 1  
      }  
    ]  
  }  
]  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |


</details>

<details>

<summary>Récupérer les détails d'une pizza</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  

Réponse du serveur

> {  
    "id": 1,  
    "nom": "Chèvre miel",  
    "pate": "fines",  
    "prix": 11,  
    "ingredients": [  
      {  
        "id": 5,  
        "name": "Chèvre",  
        "prix": 4  
      },  
      {  
        "id": 6,  
        "name": "Miel",  
        "prix": 5  
      }  
    ]  
  }  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    |


</details>

<details>

<summary>Récupérer le nom d'une pizza</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1/nom  

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1/nom  

Réponse du serveur

> {  
    "nom": "Chèvre miel"  
  }  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    |


</details>

<details>

<summary> Ajout d'une pizza</summary>  

> POST /localhost:8080/sae_rest_h_dorny_moutte/pizzas  

Requête vers le serveur  

> POST /localhost:8080/sae_rest_h_dorny_moutte/pizzas  
{  
  "nom": "Chèvre Miel",  
  "pate": "fines",  
  "ingredients": [  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Réponse du serveur

> {  
  "id": 3,  
  "nom": "Chèvre Miel",  
  "pate": "fines",  
  "prix": 0,  
  "ingredients": [  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   La pizza a été ajouté    |


</details>

<details>

<summary> Suppression d'une pizza</summary>  

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  

Requête vers le serveur

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "fines",  
  "prix": 11,  
  "ingredients": [  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    |


</details>

<details>

<summary>Modification d'une pizza</summary>  

> PUT /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  

Requête vers le serveur

> PUT /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  
{  
    "nom": "Champignon",  
    "pate": "fines",  
    "prix": 15,  
    "ingredients": [  
      {  
        "id": 4,  
        "name": "Champignon",  
        "prix": 3  
      }  
    ]  
}  

Réponse du serveur

> {  
    "id": 1,  
    "nom": "Champignon",  
    "pate": "fines",  
    "prix": 15,  
    "ingredients": [  
      {  
        "id": 4,  
        "name": "Champignon",  
        "prix": 3  
      }  
    ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    | 


</details>

<details>

<summary>Modification du nom d'une pizza</summary>  

> PATCH /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1/nom

Requête vers le serveur

> PATCH /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1/nom
{    
  "pate": "épaisse"  
}  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "épaisse",  
  "prix": 11,  
  "ingredients": [  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    |


</details>

<details>

<summary> Ajout d'un ingrédient à la pizza</summary>  

> POST /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  

Requête vers le serveur

> POST /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1  
{  
    "id": 1  
}  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "épaisse",  
  "prix": 11,  
  "ingredients": [  
    {  
      "id": 1,  
      "name": "Tomate",  
      "prix": 1  
    },  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |


</details>

<details>

<summary> Suppression d'un ingrédient de la pizza</summary>  

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1/1  

Requête vers le serveur

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/pizzas/1/5  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "épaisse",  
  "prix": 11,  
  "ingredients": [    
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   L'ingrédient n'existe pas    |


</details>

# Commande

## API Commandes

|       |       |       |       |       |
|---    |---   |---   |---    |---   |
|    **URI**   |    **Opération**    |   **MIME**    |   **Requête**    |   **Réponse**    |
|   /commandes    |   GET    |   json    |       |    liste des commandes (l1)   |
|   /commandes/{id}      |    GET   |   json    |       |    une commande (l1) ou 404   |
|   /commandes/{id}/{detail}    |   GET    |   json    |       |   le détail de la commande ou 404    |
|   /commandes    |   POST    |   json    |   commande (l2)    |   Nouvelle commande (l1)   |
|   /commandes/{id}    |   DELETE    |   json    |       |   Ancienne commande (l1)    |
|   /commandes/{id}    |   PUT    |   json    |   commande (l2)    |   commande modifiée (l1)    |
|   /commandes/{id}/{detail}    |   PATCH    |   json    |   commande (l3)    |    commande modifiéee (l1)   |
|   /commandes/{id}/{id}      |    GET   |   json    |       |    une commande (l1) ou 404   |
|   /commandes/{id}/      |    POST   |   json    |   une pizza (l4)    |    une commande (l1) ou 404   |
|   /commandes/{id}/{id}      |    DELETE   |   json    |       |    une commande (l1) ou 404   |

## Corps des requêtes

### l1

Une commande comporte un identifiant, un nom d'utilisateur, une date, un prix et des pizzas. Sa représentation JSON (l1) est la suivante :

> {
    "userNom": "Quentin",
    "id": 1,
    "nom": "Quentin",
    "date": "2004-12-20",
    "prix_final": 56,
    "pizza": [
      {
        "id": 2,
        "nom": "Ananas",
        "pate": "fines",
        "prix": 3,
        "ingredients": [
          {
            "id": 7,
            "name": "Ananas",
            "prix": 1
          }
        ]
      }
    ]
  }

### l2

Lors de la création d'une commande, on ne met pas d'identifiant, qui est générer aléatoirement.
Le prix est optionnelle, car il peut être calculer.
Lors de la modificaion d'une commande, on conserve aussi son ancien identifiant. Sa représentation JSON (l2) est la suivante :

> {
    "userNom": "Quentin",
    "nom": "Quentin",
    "date": "2004-12-20",
    "prix_final": 56,
    "pizza": [
      {
        "id": 2,
        "nom": "Ananas",
        "pate": "fines",
        "prix": 3,
        "ingredients": [
          {
            "id": 7,
            "name": "Ananas",
            "prix": 1
          }
        ]
      }
    ]
  } 

### l3  

Lors de la modification d'une partie d'un ingrédient, on ne met uniquement la colonne qui doit être modifié. Sa représentation JSON (l3) est la suivante :

> {    
    "userNoms": "Nathan"  
}  

### l4  

Lors d'un ajout d'une pizza, on ne met pas les informations de la pizza, juste l'identifiant suffi. Sa représentation JSON (l4) est la suivante :

> {  
    "id": 6  
}  

## Exemples

<details>

<summary>  Lister tous les commandes connus dans la base de données</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/commandes

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/commandes

Réponse du serveur

> [
  {
    "userNom": "Quentin",
    "id": 1,
    "nom": "Quentin",
    "date": "2004-12-20",
    "prix_final": 56,
    "pizza": [
      {
        "id": 2,
        "nom": "Ananas",
        "pate": "fines",
        "prix": 3,
        "ingredients": [
          {
            "id": 7,
            "name": "Ananas",
            "prix": 1
          }
        ]
      }
    ]
  }
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |


</details>

<details>

<summary>Récupérer les détails d'une commande</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  

Réponse du serveur

> {  
    "id": 1,  
    "nom": "Chèvre miel",  
    "pate": "fines",  
    "prix": 11,  
    "ingredients": [  
      {  
        "id": 5,  
        "name": "Chèvre",  
        "prix": 4  
      },  
      {  
        "id": 6,  
        "name": "Miel",  
        "prix": 5  
      }  
    ]  
  }  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La commande n'existe pas    |


</details>

<details>

<summary>Récupérer le nom d'utilisateur d'une commandes</summary>  

> GET /localhost:8080/sae_rest_h_dorny_moutte/commandes/1/userNom  

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/commandes/1/userNom  

Réponse du serveur

> {  
    "userNom": "Quentin"  
  }  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La commande n'existe pas    |


</details>

<details>

<summary> Ajout d'une commande </summary>  

> POST /localhost:8080/sae_rest_h_dorny_moutte/commandes  

Requête vers le serveur  

> POST /localhost:8080/sae_rest_h_dorny_moutte/commandes  
{
  "nom": "Mathis",
  "date": "2000000000",
  "pizza": [
    {
      "id": 2
    }
  ]
}

Réponse du serveur

> 

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   La pizza a été ajouté    |


</details>

<details>

<summary> Suppression d'une commande</summary>  

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  

Requête vers le serveur

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "fines",  
  "prix": 11,  
  "ingredients": [  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    |


</details>

<details>

<summary>Modification d'une commande</summary>  

> PUT /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  

Requête vers le serveur

> PUT /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  
{  
    "nom": "Champignon",  
    "pate": "fines",  
    "prix": 15,  
    "ingredients": [  
      {  
        "id": 4,  
        "name": "Champignon",  
        "prix": 3  
      }  
    ]  
}  

Réponse du serveur

> {  
    "id": 1,  
    "nom": "Champignon",  
    "pate": "fines",  
    "prix": 15,  
    "ingredients": [  
      {  
        "id": 4,  
        "name": "Champignon",  
        "prix": 3  
      }  
    ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    | 


</details>

<details>

<summary>Modification du nom d'utilisateur d'une commande</summary>  

> PATCH /localhost:8080/sae_rest_h_dorny_moutte/commandes/1/nom

Requête vers le serveur

> PATCH /localhost:8080/sae_rest_h_dorny_moutte/commandes/1/nom
{    
  "pate": "épaisse"  
}  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "épaisse",  
  "prix": 11,  
  "ingredients": [  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   La pizza n'existe pas    |


</details>

<details>

<summary> Ajout d'une pizza à la commandes</summary>  

> POST /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  

Requête vers le serveur

> POST /localhost:8080/sae_rest_h_dorny_moutte/commandes/1  
{  
    "id": 1  
}  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "épaisse",  
  "prix": 11,  
  "ingredients": [  
    {  
      "id": 1,  
      "name": "Tomate",  
      "prix": 1  
    },  
    {  
      "id": 5,  
      "name": "Chèvre",  
      "prix": 4  
    },  
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |


</details>

<details>

<summary> Suppression d'une pizza de la commande </summary>  

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/commandes/1/1  

Requête vers le serveur

> DELETE /localhost:8080/sae_rest_h_dorny_moutte/commandes/1/5  

Réponse du serveur

> {  
  "id": 1,  
  "nom": "Chèvre Miel",  
  "pate": "épaisse",  
  "prix": 11,  
  "ingredients": [    
    {  
      "id": 6,  
      "name": "Miel",  
      "prix": 5  
    }  
  ]  
}  

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   200 OK    |   La requête s'est effectuée correctement    |
|   404 NOT FOUND    |   L'ingrédient n'existe pas    |


</details>