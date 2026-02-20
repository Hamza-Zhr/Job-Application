import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ApplyFormModalComponent } from './apply-form-modal.component';

describe('ApplyFormModalComponent', () => {
  let component: ApplyFormModalComponent;
  let fixture: ComponentFixture<ApplyFormModalComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ApplyFormModalComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ApplyFormModalComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
