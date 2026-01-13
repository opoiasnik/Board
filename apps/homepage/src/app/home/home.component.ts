import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Observable } from 'rxjs';
import { StoryblokService } from '@app/storyblok';
import { HeroComponent } from '@app/ui';
import { FeaturesComponent } from '@app/ui';
import { ContentSectionComponent } from '@app/ui';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [
    CommonModule,
    HeroComponent,
    FeaturesComponent,
    ContentSectionComponent,
  ],
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.scss'],
})
export class HomeComponent implements OnInit {
  content$: Observable<any>;

  constructor(private storyblok: StoryblokService) {
    this.content$ = this.storyblok.getStory('home');
  }

  ngOnInit(): void {}
}
