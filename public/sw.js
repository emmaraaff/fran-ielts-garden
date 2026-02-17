const CACHE_NAME = 'fran-garden-v1';
const PRECACHE_URLS = [
  '/',
  '/index.html',
  '/js/main.js',
  '/css/garden.css',
  '/css/animations.css',
  '/css/responsive.css',
  '/manifest.json',
  '/images/plants/seed.svg',
  '/images/plants/sprout.svg',
  '/images/plants/growing.svg',
  '/images/plants/flowering.svg',
  '/images/plants/blooming.svg'
];

self.addEventListener('install', function(event) {
  event.waitUntil(
    caches.open(CACHE_NAME)
      .then(function(cache) {
        return cache.addAll(PRECACHE_URLS);
      })
      .then(function() {
        return self.skipWaiting();
      })
  );
});

self.addEventListener('activate', function(event) {
  event.waitUntil(
    caches.keys().then(function(keys) {
      return Promise.all(
        keys
          .filter(function(key) { return key !== CACHE_NAME; })
          .map(function(key) { return caches.delete(key); })
      );
    }).then(function() {
      return self.clients.claim();
    })
  );
});

self.addEventListener('fetch', function(event) {
  event.respondWith(
    caches.match(event.request)
      .then(function(cached) {
        return cached || fetch(event.request);
      })
  );
});
