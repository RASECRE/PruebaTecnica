import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-upload-document',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './upload-document.html'
})
export class UploadDocumentComponent {

  documento = {
    nombre: '',
    descripcion: '',
    archivo: null as File | null,
    autorizadores: [] as string[]
  };

  usuarios: string[] = ['Admin', 'Supervisor', 'Estudiante'];

  onFileChange(event: any) {
    this.documento.archivo = event.target.files[0];
  }

  guardar() {
    console.log(this.documento);
    alert('Documento enviado');
  }
}
