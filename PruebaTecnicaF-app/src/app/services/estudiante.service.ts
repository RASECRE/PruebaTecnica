import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ResponseEstudiantes } from '../models/estudiante';

@Injectable({
  providedIn: 'root'
})
export class EstudianteService {

  private apiUrl = 'http://localhost:8080/api/estudiantes';

  constructor(private http: HttpClient) {}

  getEstudiantes(): Observable<ResponseEstudiantes> {
    return this.http.get<ResponseEstudiantes>(this.apiUrl);
  }
}
