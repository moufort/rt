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
Lors de la modificaion total d'un ingrédient, on conserve aussi son ancien identifiant. Sa représentation JSON (l2) est la suivante :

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

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients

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

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1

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

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1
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

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients/1/name

Requête vers le serveur

> GET /localhost:8080/sae_rest_h_dorny_moutte/ingredients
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
|   /pizzas/{id}/{id}      |    GET   |   json    |       |    un ingredient (l5) ou 404   |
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
        "name": "ChÃ¨vre",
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
Lors de la modificaion total d'une pizza, on conserve aussi son ancien identifiant. Sa représentation JSON (l2) est la suivante :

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

Lors d'un ajout d'un ingrédient, on ne met pas les informations de la pizza. Sa représentation JSON (l4) est la suivante :

> {
    "id": 6
}

### l5  

On peut récupérer un ingredient sur une pizza. Sa représentation JSON (l5) est la suivante :

> {
    "id": 6,
    "name": "Miel",
    "prix": 5
}

## Exemples  

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


</details>

<details>

<summary>  Lister tous les ingrédients connus dans la base de données</summary>  

> GET /api/v1/ingredients

Requête vers le serveur

> GET /api/v1/ingredients
[  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Réponse du serveur

> [  
    {  
        "id": "f38806a8-7c85-49ef-980c-149dcd81d306",  
        "name": "mozzarella"  
    },  
    {  
        "id": "d36903e1-0cc0-4bd6-a0ed-e0e9bf7b4037",  
        "name": "jambon"  
    }  
]

Codes de status HTTP 

|       |       |
|---    |---   |
|    **Status**   |    **Description**    |
|   201 CREATED    |   L'ingrédient a été ajouté    |
|       |       | 
|       |       | 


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

## Exemples