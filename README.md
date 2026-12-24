# Alkogol

Fabric mod for Minecraft 26.3 that adds four drinkable items to a vanilla brewing stand.

## Drinks

| Drink | Hunger restored | Effects |
|---|---:|---|
| Braga (base mash) | 1 | None |
| Beer | 3 | Nausea I for 8 seconds |
| Wine | 2 | Nausea I for 12 seconds; Weakness I for 15 seconds |
| Vodka | 0 | Nausea I for 20 seconds; Slowness I for 20 seconds; Blindness for 3 seconds |

Every drink returns an empty glass bottle.

## Brewing recipes

| Input | Reagent | Result |
|---|---|---|
| Water bottle | Sugar | Braga |
| Braga | Wheat | Beer |
| Braga | Potato | Vodka |
| Braga | Sweet berries | Wine |

## Requirements

- Minecraft 26.3
- Fabric Loader 0.20.1 or newer
- Fabric API
- Java 25 or newer

## Build

```bash
./gradlew build
```

The mod JAR is created in `build/libs/`.

## Item IDs

- `alkogol:base_mash`
- `alkogol:beer`
- `alkogol:wine`
- `alkogol:vodka`
