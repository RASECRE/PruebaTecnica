import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EstudianteService } from '../../services/estudiante.service';
import { Estudiante, ResponseEstudiantes } from '../../models/estudiante';

@Component({
  selector: 'app-estudiantes',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './estudiantes.html'
})
export class EstudiantesComponent implements OnInit {

  estudiantes: Estudiante[] = [];
  mensaje: string = '';

  constructor(private estudianteService: EstudianteService) {}

  ngOnInit(): void {
  this.estudianteService.getEstudiantes().subscribe({
    next: (resp: any) => {

  console.log("RESPUESTA BACKEND:", resp);

  this.estudiantes = resp.estudiantes;
  this.mensaje = resp.status_message;
}
,
    error: (err) => console.error(err)
  });
}

}
