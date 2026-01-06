import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import { Beneficio, TransferRequest } from '../models/beneficio';

@Injectable({
  providedIn: 'root'
})
export class BeneficioService {

  private apiUrl = 'http://localhost:8080/api/v1/beneficios';

  constructor(private http: HttpClient) { }

  /**
   * Listar todos os beneficiários
   */
  listarTodos(): Observable<Beneficio[]> {
    return this.http.get<Beneficio[]>(this.apiUrl)
      .pipe(
        catchError(this.handleError)
      );
  }

  /**
   * Buscar beneficiário por ID
   */
  buscarPorId(id: number): Observable<Beneficio> {
    return this.http.get<Beneficio>(`${this.apiUrl}/${id}`)
      .pipe(
        catchError(this.handleError)
      );
  }

  /**
   * Criar novo beneficiário
   */
  criar(beneficio: Beneficio): Observable<Beneficio> {
    return this.http.post<Beneficio>(this.apiUrl, beneficio)
      .pipe(
        tap(() => console.log('Beneficiário criado com sucesso')),
        catchError(this.handleError)
      );
  }

  /**
   * Atualizar beneficiário existente
   */
  atualizar(id: number, beneficio: Beneficio): Observable<Beneficio> {
    return this.http.put<Beneficio>(`${this.apiUrl}/${id}`, beneficio)
      .pipe(
        tap(() => console.log('Beneficiário atualizado com sucesso')),
        catchError(this.handleError)
      );
  }

  /**
   * Deletar beneficiário
   */
  deletar(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`)
      .pipe(
        tap(() => console.log('Beneficiário deletado com sucesso')),
        catchError(this.handleError)
      );
  }

  /**
   * Transferir valor entre beneficiários
   */
  transferir(request: TransferRequest): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/transfer`, request)
      .pipe(
        tap(() => console.log('Transferência realizada com sucesso')),
        catchError(this.handleError)
      );
  }

  /**
   * Tratamento centralizado de erros
   */
  private handleError(error: HttpErrorResponse) {
    let errorMessage = 'Erro desconhecido';

    if (error.error instanceof ErrorEvent) {
      // Erro do lado do cliente
      errorMessage = `Erro: ${error.error.message}`;
    } else {
      // Erro do servidor
      if (error.error && error.error.erro) {
        errorMessage = error.error.erro;
      } else if (error.error && error.error.detalhes) {
        errorMessage = error.error.detalhes;
      } else {
        errorMessage = `Erro ${error.status}: ${error.statusText}`;
      }
    }

    console.error(errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}

