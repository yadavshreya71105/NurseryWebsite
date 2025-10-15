import { Routes } from '@angular/router';
import { HomeComponent } from './home/home.component';
import { NavbarComponent } from './navbar/navbar.component';
import { AboutusComponent } from './aboutus/aboutus.component';
import { RegisterComponent } from './register/register.component';
import { LoginComponent } from './login/login.component';
import { GalleryComponent } from './gallery/gallery.component';
import { AdminloginComponent } from './adminlogin/adminlogin.component';
import { FeedbackComponent } from './feedback/feedback.component';
import { ProductComponent } from './product/product.component';
import { ItemsComponent } from './items/items.component';
import { CartComponent } from './cart/cart.component';
import { ContactComponent } from './contact/contact.component';
import { ViewcartComponent } from './viewcart/viewcart.component';
import { ViewordersComponent } from './vieworders/vieworders.component';
import { ViewfeedbackComponent } from './viewfeedback/viewfeedback.component';

export const routes: Routes = [
    { path: '', component: HomeComponent },
    { path: 'about', component: AboutusComponent },
    { path: 'navbar', component: NavbarComponent },
    { path: 'login', component: LoginComponent },
    { path: 'register', component: RegisterComponent },
    { path: 'adminlogin', component: AdminloginComponent },
    { path: 'gallery', component: GalleryComponent },
    { path: 'feedback', component: FeedbackComponent },
    { path: 'product', component: ProductComponent },
    { path: 'items', component: ItemsComponent },
    { path: 'cart', component: CartComponent },
    { path: 'contact', component: ContactComponent },
    { path: 'viewcart', component: ViewcartComponent },
    { path: 'vieworders', component: ViewordersComponent },
    { path: 'viewfeedback', component: ViewfeedbackComponent }


];
