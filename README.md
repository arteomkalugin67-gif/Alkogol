# Alkogol

Fabric mod for Minecraft 26.3 that adds eight drinkable items to a vanilla brewing stand.

## Drinks

| Drink | Hunger restored | Effects |
|---|---:|---|
| Braga (base mash) | 1 | None |
| Beer | 3 | Nausea I for 8 seconds |
| Wine | 2 | Nausea I for 12 seconds; Weakness I for 15 seconds |
| Vodka | 0 | Nausea I for 20 seconds; Slowness I for 20 seconds; Blindness for 3 seconds |
| Cider | 2 | Nausea I for 5 seconds |
| Mead | 2 | Nausea I for 6 seconds |
| Rum | 0 | Nausea I for 12 seconds; Slowness I for 8 seconds |
| Whiskey | 0 | Nausea I for 16 seconds; Weakness I for 10 seconds |

Every drink returns an empty glass bottle.

## Brewing recipes

| Input | Reagent | Result |
|---|---|---|
| Water bottle | Sugar | Braga |
| Braga | Wheat | Beer |
| Braga | Potato | Vodka |
| Braga | Sweet berries | Wine |
| Braga | Apple | Cider |
| Water bottle | Honey bottle | Mead |
| Braga | Sugar | Rum |
| Braga | Wheat seeds | Whiskey |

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
- `alkogol:cider`
- `alkogol:mead`
- `alkogol:rum`
- `alkogol:whiskey`
