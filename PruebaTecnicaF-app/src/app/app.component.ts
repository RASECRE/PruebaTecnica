import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EstudiantesComponent } from './components/estudiantes/estudiantes.component';
import { UploadDocumentComponent } from './components/upload-document/upload-document.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [
    CommonModule,
    EstudiantesComponent,
    UploadDocumentComponent
  ],
  templateUrl: './app.component.html'
})
export class AppComponent {}
