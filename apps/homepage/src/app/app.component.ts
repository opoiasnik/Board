import { Component, OnInit } from '@angular/core';
import { StoryblokService } from '@app/storyblok';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss'],
})
export class AppComponent implements OnInit {
  constructor(private storyblok: StoryblokService) {}

  ngOnInit(): void {
    this.storyblok.init();
  }
}
