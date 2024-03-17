# API Ingredients

|       |       |       |       |       |
|---    |---   |---   |---    |---   |
|    **URI**   |    **Opération**    |   **MIME**    |   **Requête**    |   **Réponse**    |
|   /ingredients    |   GET    |   json    |       |    liste des ingrédients (l1)   |
|       |       |       |       |       |
|       |       |       |       |       |

# Corps des requêtes

### l1

description

> {  
    "id": "1",  
    "nom": "mozzarella"  
}  

# Exemples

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