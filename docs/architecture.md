# TrackFinBuddy Architecture & Schema

## App architecture (MVVM)

**Layers**
- **UI (Jetpack Compose)**: Screens, navigation, and state holders for user inputs.
- **ViewModel**: Owns UI state and coordinates use-cases for expenses, categories, friends, and splits.
- **Repository**: Single source of truth that orchestrates Room DAOs.
- **Room database**: Offline storage using a local SQLite database.

**Packages**
- `com.trackfinbuddy.app.ui`: Compose screens, navigation, themes.
- `com.trackfinbuddy.app.data`: Entities, DAOs, Room database, repository.

## Database schema

**categories**
- `id` (PK)
- `name`
- `parent_id` (nullable) → `categories.id` for sub-categories
- `is_default` (bool)

**payment_sources**
- `id` (PK)
- `name` (e.g., Cash, SBI, HDFC)
- `source_type` (enum: CASH, BANK_ACCOUNT)
- `track_balance` (bool)
- `current_balance` (nullable)

**expenses**
- `id` (PK)
- `amount`
- `category_id` (FK → categories.id)
- `payment_source_id` (FK → payment_sources.id)
- `date`
- `note` (nullable)

**friends**
- `id` (PK)
- `name`

**split_expenses**
- `id` (PK)
- `expense_id` (FK → expenses.id)
- `friend_id` (FK → friends.id)
- `amount`
- `direction` (enum: FRIEND_OWES_USER, USER_OWES_FRIEND)
- `is_settled` (bool)

## Core flows

### Expense entry
1. User enters amount, category, date, and payment source.
2. Expense is stored in `expenses`.
3. Optional split entries are stored in `split_expenses`.

### Friend splits
- If user paid: create split rows with `direction = FRIEND_OWES_USER`.
- If friend paid: create split rows with `direction = USER_OWES_FRIEND`.
- Pending balances are derived by aggregating unsettled rows.

### Analytics
- Use date ranges to aggregate totals per month, category, and time period.
- Charts can be generated locally without network access.

## Next implementation steps

1. **Complete ViewModels** for expenses, categories, payment sources, and friends.
2. **Create selection dialogs** for categories and payment sources.
3. **Implement split expense UI** to assign friends and amounts.
4. **Analytics charts** using local chart library (offline).
5. **Optional balance tracking** for bank accounts.
