import { Component } from '@angular/core';
import {FormBuilder, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {NgbActiveModal} from "@ng-bootstrap/ng-bootstrap";
import {ApplyServiceService} from "../services/apply-service.service";
import {NgClass, NgIf} from "@angular/common";
import {RecaptchaFormsModule, RecaptchaModule} from "ng-recaptcha-2";

@Component({
  selector: 'app-apply-form-modal',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    NgClass,
    NgIf,
    RecaptchaFormsModule,
    RecaptchaModule,

  ],
  templateUrl: './apply-form-modal.component.html',
  styleUrl: './apply-form-modal.component.css'
})
export class ApplyFormModalComponent {

  ApplyForm! : FormGroup;

  constructor(private fb : FormBuilder,
              private activeModal : NgbActiveModal,
              private applyService : ApplyServiceService) {

  }

  ngOnInit(){
    this.ApplyForm = this.fb.group({

        firstName: ['', Validators.required],
        lastName: ['', Validators.required],
        email: ['', [Validators.required, Validators.email]],
        phone: ['', [Validators.required, Validators.pattern(/^\d{10}$/)]],
        resume: [null, Validators.required],
        recaptcha: [null, Validators.required]
    });
  }

  isInvalid(field: string): boolean {
    const control = this.ApplyForm.get(field);
    return !!(control && control.invalid && (control.dirty || control.touched));
  }

  Submit(){
    if (this.ApplyForm.invalid){
      this.ApplyForm.markAllAsTouched();
    }

    const formData = new FormData();

    formData.append('firstName', this.ApplyForm.get('firstName')?.value);
    formData.append('lastName', this.ApplyForm.get('lastName')?.value);
    formData.append('email', this.ApplyForm.get('email')?.value);
    formData.append('phone', this.ApplyForm.get('phone')?.value);
    formData.append('resume', this.ApplyForm.get('resume')?.value);
    formData.append('recaptcha', this.ApplyForm.get('recaptcha')?.value);

    this.applyService.submitApplication(formData)
      .subscribe({
        next: (response) => {
          console.log('Application submitted successfully', response);
          alert('Application submitted successfully!');
          this.activeModal.close();
        },
        error: (error) =>{
          console.log('Error submitting application', error);
          alert('Error submitting application');
        }
      });

  }

  protected closeModal() {
      this.activeModal.close();
  }

  onFileChange(event: any) {
    const file = event.target.files[0];
    if (file) {
      this.ApplyForm.patchValue({ resume: file });
      this.ApplyForm.get('resume')?.markAsTouched();
    }
  }

  onCaptchaResolved(token: string | null) {
    if (token) {
      this.ApplyForm.get('recaptcha')?.setValue(token);
    } else {
      this.ApplyForm.get('recaptcha')?.setValue(null);
    }
  }
}
