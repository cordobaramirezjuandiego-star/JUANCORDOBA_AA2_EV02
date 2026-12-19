import { platformBrowserDynamic } from '@angular/platform-browser-dynamic';
import { AppModule } from './app/app.module';

// Punto de entrada: inicia el módulo principal de Angular.
platformBrowserDynamic()
  .bootstrapModule(AppModule)
  .catch((error) => console.error(error));
