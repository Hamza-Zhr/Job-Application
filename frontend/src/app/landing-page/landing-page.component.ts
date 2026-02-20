import { Component } from '@angular/core';
import {NgbModal, NgbModule} from "@ng-bootstrap/ng-bootstrap";
import {ApplyFormModalComponent} from "../apply-form-modal/apply-form-modal.component";
import {CommonModule} from "@angular/common";

@Component({
  selector: 'app-landing-page',
  standalone: true,
  imports: [
    CommonModule,
    NgbModule
  ],
  templateUrl: './landing-page.component.html',
  styleUrl: './landing-page.component.css'
})
export class LandingPageComponent {

  constructor(private modal : NgbModal) {
  }

  protected openModal() {
      this.modal.open(ApplyFormModalComponent, {
        backdrop: 'static',
        keyboard: false,
        size: 'lg'  // <- important
      });
  }
}
