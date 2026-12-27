# First Compose App

A learning Android app that shows a Reddit-style news feed from [Lemmy](https://join-lemmy.org/) (`lemmy.world`), built with Jetpack Compose.

## Screenshots

| Feed | Comments | Favourites |
| --- | --- | --- |
| ![News feed](docs/screenshots/feed.png) | ![Comments](docs/screenshots/comments.png) | ![Favourites](docs/screenshots/favourites.png) |

## Features

### News feed (Home)

- **Hot posts** from all communities, with cursor-based infinite scrolling (loads more when you are near the end of the list)
- **Post cards** with community avatar, title/body text, optional image, and stats (views, shares, comments, likes)
- **Like / favourite**: tap the heart on a post to save it locally; liked posts show a filled red heart on the feed
- **Swipe to dismiss**: swipe a post end-to-start to remove it from the current feed session (does not affect the Lemmy API or your favourites)
- **Open comments**: tap the comment action on a post to open the comments screen
- **Pagination states**: bottom loading indicator while the next page loads; snackbar with **Retry** on failure so posts already on screen stay visible
- **Full-screen loading** on the first fetch; **error** handling with retry when the list is still empty

### Favourites

- **Favourites tab** lists posts you liked, persisted on device with Room
- Same **NewsCard** UI as the feed; tap the heart again to remove a post from favourites
- Empty state when you have not liked anything yet

### Comments

- **Full-screen comments** for a post, with upvotes, downvotes, and score per comment
- Top app bar with back navigation to the feed

### Profile

- **Placeholder** tab (simple demo screen) for future work

### Navigation

- **Bottom navigation**: Home, Profile, Favourites
- **Type-safe routes** with Kotlin Serialization (`Comments(postId)`, etc.) and Navigation Compose nested graphs

## Tech stack

- [Kotlin](https://kotlinlang.org/) 2.4
- [Jetpack Compose](https://developer.android.com/compose) with Material 3 (including `SwipeToDismissBox`)
- [Navigation Compose](https://developer.android.com/develop/ui/compose/navigation) with type-safe destinations
- [Kotlin Serialization](https://github.com/Kotlin/kotlinx.serialization) for navigation routes
- [Hilt](https://dagger.dev/hilt/) for dependency injection
- [Room](https://developer.android.com/training/data-storage/room) for favourite posts
- [Retrofit](https://square.github.io/retrofit/) with Gson, plus OkHttp logging
- [Coil 3](https://coil-kt.github.io/coil/) for image loading
- MVVM with clean-architecture layers (data / domain / presentation)

## Project structure

```
app/src/main/java/com/example/firstcomposeapp/
├── data/
│   ├── db/           # Room database, DAO, favourite post entities
│   ├── mappers/      # DTO / DB ↔ domain mappers
│   ├── network/      # Retrofit API and response models
│   └── repository/   # LemmyRepository implementation
├── domain/
│   ├── entities/
│   ├── repositories/
│   └── usecases/     # Feed load/observe, comments, favourites, remove post
├── di/               # Hilt modules and Application class
├── navigation/       # Nav graphs and serializable routes
├── presentation/
│   ├── comments/
│   ├── favourites/
│   ├── main/         # Activity, scaffold, bottom bar
│   └── news/         # Feed UI, ViewModel, NewsCard
├── samples/          # Standalone Compose samples and previews
└── ui/theme/         # Colors, typography and theme
```

## Getting started

### Requirements

- Android Studio (a recent version that supports AGP 9.x)
- JDK 11 (matches `compileOptions` in the app module)
- An Android device or emulator running Android 11 (API 30) or higher

### Build and run

```bash
git clone https://github.com/JustAntis/compose_app.git
cd compose_app
./gradlew assembleDebug
```

Or open the project in Android Studio and run the `app` configuration.

No API key is needed; the app uses the public Lemmy API.

## Data sources

### Remote (Lemmy API v3)

All feed and comment content comes from [Lemmy API v3](https://join-lemmy.org/api/) on `lemmy.world`:

- `GET post/list` — paginated news feed (`page_cursor` for the next page)
- `GET comment/list` — comments for a post

### Local (Room)

- Table `favourite_posts` stores liked posts (full snapshot for offline favourites list)
- Feed like state on Home is derived by combining in-memory feed data with favourite IDs from the database
- Removing a post via swipe only updates the in-memory feed list for the current session

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.