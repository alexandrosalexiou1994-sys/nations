import { ComponentFixture, TestBed } from '@angular/core/testing';

import { MaxRatioComponent } from './max-ratio.component';

describe('MaxRatioComponent', () => {
  let component: MaxRatioComponent;
  let fixture: ComponentFixture<MaxRatioComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [MaxRatioComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(MaxRatioComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
