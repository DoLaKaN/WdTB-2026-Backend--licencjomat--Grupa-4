# Schemat bazy danych

Plik generują reguły projektu (panel Maven → Lifecycle → verify). Nie edytujcie go ręcznie.

Tabele: 6 · kolumny: 36 · relacje: 4 × @ManyToOne, 1 × @OneToMany, 1 × @OneToOne, 0 × @ManyToMany

| Tabela | Encja | Kolumny | Klucze obce |
|---|---|---|---|
| customer | Customer | 6 | user_account_id |
| notification | Notification | 6 | sale_id |
| pricing_rule | PricingRule | 6 | product_id |
| product | Product | 5 | — |
| sale | Sale | 8 | customer_id, product_id |
| user_account | UserAccount | 5 | — |

```mermaid
erDiagram
    customer {
        Long id PK
        String company_name
        String contact_email
        String contact_phone
        String tax_number
        Long user_account_id FK
    }
    notification {
        Long id PK
        String message
        Long sale_id FK
        LocalDateTime scheduled_at
        LocalDateTime sent_at
        NotificationType type
    }
    pricing_rule {
        Long id PK
        BigDecimal discount_percent
        String name
        Long product_id FK
        LocalDate valid_from
        LocalDate valid_until
    }
    product {
        Long id PK
        Integer available_quantity
        String name
        BigDecimal price
        Integer validity_days
    }
    sale {
        Long id PK
        Long customer_id FK
        LocalDate expires_on
        String license_key
        Long product_id FK
        LocalDate purchased_on
        SaleStatus status
        BigDecimal total_price
    }
    user_account {
        Long id PK
        LocalDateTime created_at
        String display_name
        String email
        AccountRole role
    }
    customer ||--o{ sale : "customer_id"
    product ||--o{ pricing_rule : "product_id"
    product ||--o{ sale : "product_id"
    sale ||--o{ notification : "sale_id"
    user_account |o--o| customer : "user_account_id"
```
