import { NgModule, ModuleWithProviders } from '@angular/core';
import { HttpClientModule } from '@angular/common/http';
import { StoryblokService, StoryblokConfig } from './storyblok.service';

@NgModule({
  imports: [HttpClientModule],
  providers: [StoryblokService],
})
export class StoryblokModule {
  static forRoot(config: StoryblokConfig): ModuleWithProviders<StoryblokModule> {
    return {
      ngModule: StoryblokModule,
      providers: [
        {
          provide: 'STORYBLOK_CONFIG',
          useValue: config,
        },
      ],
    };
  }
}

