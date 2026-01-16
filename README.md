# DROPP - Modern E-Commerce Android App

A modern, feature-rich e-commerce Android application built with Kotlin, featuring a clean UI/UX design inspired by contemporary streetwear shopping experiences.

## About

DROPP is a fully functional e-commerce application that provides users with a seamless shopping experience for streetwear and fashion products. The app features product browsing, favorites management, shopping cart functionality, and a complete checkout process.

**Design Inspiration:** This project's UI/UX design is based on the Figma design from [this YouTube tutorial](https://youtu.be/t02uWGvRZp0?si=hLJ-EUp15q9Dg4IQ).

## Features

### Home
- Featured products carousel
- Promotional banners
- Quick access to product categories
- Horizontal scrolling product list
- Notification bell for updates

### Shop
- Grid layout product display (2 columns)
- Category filtering (All, T-Shirts, Hoodies, Bottoms)
- Search functionality
- Add to favorites directly from shop
- Product cards with images, descriptions, and pricing

### Favorites
- Grid view of favorited products
- Quick add/remove favorites
- Clear all favorites option
- Empty state handling
- Persistent favorites across sessions

### My Bag (Cart)
- Cart item management
- Quantity controls (increase/decrease)
- Item count display
- Remove items from cart
- Checkout button
- Empty cart state

### Profile
- User information display
- Quick actions (Orders, Favorites, Settings)
- Menu items (Help Center, Payment Methods, Addresses)
- Developer tools (Seed Data)
- Logout functionality

### Authentication
- Email/Password login
- User registration
- Firebase Authentication integration
- Session management

### Product Management
- Auto-seed products on first launch
- Firebase Firestore integration
- Real-time product updates
- Product categories and filtering

## Tech Stack

### Core
- **Language:** Kotlin
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34 (Android 14)
- **Architecture:** MVVM (Model-View-ViewModel)

### Libraries & Dependencies
- **UI Framework:** Android Jetpack
  - ViewBinding
  - LiveData
  - ViewModel
  - Fragment
  - RecyclerView
  
- **Backend & Database:**
  - Firebase Authentication
  - Firebase Firestore
  - Firebase Storage
  
- **Image Loading:**
  - Glide
  
- **UI Components:**
  - Material Design 3
  - ConstraintLayout
  - CardView
  - RecyclerView
  
- **Coroutines:**
  - Kotlin Coroutines
  - Coroutines Flow

## Project Structure

```
app/
├── src/main/
│   ├── java/com/university/dropp/
│   │   ├── data/
│   │   │   ├── model/          # Data models
│   │   │   ├── repository/     # Data repositories
│   │   │   └── seeder/         # Product seeder
│   │   ├── ui/
│   │   │   ├── activity/       # Activities
│   │   │   ├── adapter/        # RecyclerView adapters
│   │   │   ├── fragment/       # Fragments
│   │   │   └── viewmodel/      # ViewModels
│   │   └── utils/              # Utility classes
│   └── res/
│       ├── drawable/           # Icons and drawables
│       ├── font/               # Custom fonts (Inter)
│       ├── layout/             # XML layouts
│       ├── menu/               # Menu resources
│       └── values/             # Colors, strings, themes
```

## Design Features

- **Typography:** Inter font family (Google Fonts)
- **Color Scheme:** Minimalist black & white with accent colors
- **UI Style:** Modern, clean, and minimalist
- **Card Design:** Rounded corners with subtle shadows
- **Icons:** Material Design icons
- **Bottom Navigation:** 5 tabs (Home, Shop, Favorites, Bag, Profile)

## Getting Started

### Prerequisites
- Android Studio Hedgehog | 2023.1.1 or newer
- JDK 17 or higher
- Android SDK 34
- Firebase account

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/DROPP.git
   cd DROPP
   ```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

3. **Firebase Setup**
   - Create a new Firebase project at [Firebase Console](https://console.firebase.google.com)
   - Add an Android app to your Firebase project
   - Download `google-services.json`
   - Place it in `app/` directory
   - Enable Authentication (Email/Password)
   - Enable Firestore Database
   - Enable Storage

4. **Build and Run**
   - Sync Gradle files
   - Build the project
   - Run on emulator or physical device

### First Launch

On first launch, the app will automatically seed 10 sample products to Firestore. You can also manually seed products from:
- Profile → Developer Tools → Seed Data

## Screenshots

*(Add your app screenshots here)*

## Key Functionalities

### Auto-Seed Products
Products are automatically seeded to Firestore on the first app launch using SharedPreferences to track seeding status.

### Favorites Management
- Add/remove products from favorites
- Favorites stored in Firestore per user
- Real-time sync across devices

### Shopping Cart
- Add products to cart
- Adjust quantities
- Remove items
- Persistent cart data

### User Authentication
- Secure login/registration
- Firebase Authentication
- Session persistence

## Firebase Collections

### Products
```kotlin
{
  id: String
  name: String
  price: Double
  description: String
  imageUrl: String
  category: String
  stock: Int
  rating: Double
  reviewCount: Int
}
```

### Favorites
```kotlin
{
  id: String
  userId: String
  productId: String
  addedAt: Timestamp
}
```

### Cart
```kotlin
{
  id: String
  userId: String
  productId: String
  quantity: Int
  addedAt: Timestamp
}
```

## Future Enhancements

- Order history
- Payment integration
- Product reviews and ratings
- Push notifications
- Wishlist sharing
- Product recommendations
- Dark mode support
- Multi-language support
- Size selection for products
- Color variants

## Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Author

**Kholil Mustofa**
- GitHub: [@kholilmustofa](https://github.com/kholilmustofa)

## Acknowledgments

- UI/UX Design inspiration from [this Figma design](https://youtu.be/t02uWGvRZp0?si=hLJ-EUp15q9Dg4IQ)
- Material Design guidelines
- Firebase documentation
- Android Jetpack documentation

## Contact

For any questions or feedback, please reach out:
- Email: kholilmoestofa954@gmail.com
- LinkedIn: [Kholil Mustofa](https://www.linkedin.com/in/kholil-mustofa-25b669335/)

---

**Made with Kotlin & Firebase**
