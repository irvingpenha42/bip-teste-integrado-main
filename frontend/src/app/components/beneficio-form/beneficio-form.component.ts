import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { BeneficioService } from '../../services/beneficio.service';
import { NotificationService } from '../../services/notification.service';
import { Beneficio } from '../../models/beneficio';

@Component({
  selector: 'app-beneficio-form',
  templateUrl: './beneficio-form.component.html',
  styleUrls: ['./beneficio-form.component.css']
})
export class BeneficioFormComponent implements OnInit {

  form!: FormGroup;
  loading = false;
  submitting = false;
  isEdicao = false;
  beneficioId: number | null = null;
  error: string | null = null;

  constructor(
    private beneficioService: BeneficioService,
    private notificationService: NotificationService,
    private formBuilder: FormBuilder,
    private route: ActivatedRoute,
    private router: Router
  ) {
    this.initForm();
  }

  ngOnInit(): void {
    this.route.params.subscribe(params => {
      if (params['id']) {
        this.beneficioId = params['id'];
        this.isEdicao = true;
        this.carregarBeneficiario();
      }
    });
  }

  /**
   * Inicializar formulário
   */
  private initForm(): void {
    this.form = this.formBuilder.group({
      nome: ['', [Validators.required, Validators.minLength(3)]],
      descricao: ['', [Validators.maxLength(255)]],
      valor: ['', [Validators.required, Validators.min(0)]],
      ativo: [true, Validators.required]
    });
  }

  /**
   * Carregar dados do beneficiário para edição
   */
  private carregarBeneficiario(): void {
    if (!this.beneficioId) return;

    this.loading = true;
    this.beneficioService.buscarPorId(this.beneficioId).subscribe({
      next: (beneficio) => {
        this.form.patchValue({
          nome: beneficio.nome,
          descricao: beneficio.descricao,
          valor: beneficio.valor,
          ativo: beneficio.ativo
        });
        this.loading = false;
      },
      error: (erro) => {
        this.error = 'Erro ao carregar beneficiário: ' + erro.message;
        this.notificationService.error(this.error);
        this.loading = false;
      }
    });
  }

  /**
   * Submeter formulário
   */
  onSubmit(): void {
    if (this.form.invalid) {
      this.notificationService.warning('Formulário inválido. Verifique os campos.');
      return;
    }

    this.submitting = true;
    this.error = null;

    const beneficio: Beneficio = this.form.value;

    if (this.isEdicao && this.beneficioId) {
      // Atualizar
      this.beneficioService.atualizar(this.beneficioId, beneficio).subscribe({
        next: () => {
          this.notificationService.success('Beneficiário atualizado com sucesso');
          this.router.navigate(['/beneficios', this.beneficioId]);
          this.submitting = false;
        },
        error: (erro) => {
          this.error = 'Erro ao atualizar: ' + erro.message;
          this.notificationService.error(this.error);
          this.submitting = false;
        }
      });
    } else {
      // Criar novo
      this.beneficioService.criar(beneficio).subscribe({
        next: (novo) => {
          this.notificationService.success('Beneficiário criado com sucesso');
          this.router.navigate(['/beneficios', novo.id]);
          this.submitting = false;
        },
        error: (erro) => {
          this.error = 'Erro ao criar: ' + erro.message;
          this.notificationService.error(this.error);
          this.submitting = false;
        }
      });
    }
  }

  /**
   * Cancelar e voltar
   */
  cancelar(): void {
    if (this.isEdicao && this.beneficioId) {
      this.router.navigate(['/beneficios', this.beneficioId]);
    } else {
      this.router.navigate(['/beneficios']);
    }
  }

  /**
   * Getters para validação do formulário
   */
  get nome() {
    return this.form.get('nome');
  }

  get descricao() {
    return this.form.get('descricao');
  }

  get valor() {
    return this.form.get('valor');
  }

  get ativo() {
    return this.form.get('ativo');
  }

  /**
   * Verificar se campo tem erro
   */
  hasError(fieldName: string, errorName: string): boolean {
    const field = this.form.get(fieldName);
    return !!(field && field.hasError(errorName) && (field.dirty || field.touched));
  }
}
