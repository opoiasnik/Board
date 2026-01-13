import { Injectable, Inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map, shareReplay } from 'rxjs/operators';

export interface StoryblokConfig {
  accessToken: string;
  version?: 'draft' | 'published';
  region?: string;
}

@Injectable({
  providedIn: 'root',
})
export class StoryblokService {
  private readonly apiUrl = 'https://api.storyblok.com/v2/cdn/stories';
  private config: StoryblokConfig;
  private bridge: any;

  constructor(
    @Inject('STORYBLOK_CONFIG') config: StoryblokConfig,
    private http: HttpClient
  ) {
    this.config = {
      version: 'published',
      region: 'us',
      ...config,
    };
  }

  init(): void {
    if (typeof window !== 'undefined' && (window as any).storyblokBridge) {
      this.bridge = new (window as any).storyblokBridge();
      this.bridge.on(['input', 'published', 'change'], (payload: any) => {
        if (payload.action === 'input') {
          this.config.version = 'draft';
        }
      });
    }
  }

  getStory(slug: string): Observable<any> {
    const url = `${this.apiUrl}/${slug}`;
    const params = {
      token: this.config.accessToken,
      version: this.config.version || 'published',
    };

    return this.http.get(url, { params }).pipe(
      map((response: any) => response.story),
      shareReplay(1)
    );
  }

  getStories(params?: any): Observable<any> {
    const url = this.apiUrl;
    const queryParams = {
      token: this.config.accessToken,
      version: this.config.version || 'published',
      ...params,
    };

    return this.http.get(url, { params: queryParams }).pipe(
      map((response: any) => response.stories),
      shareReplay(1)
    );
  }
}

