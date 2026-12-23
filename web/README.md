# FashionStore — Modern web edition

This is a separate React + Vite implementation of the original Java/JSP FashionStore. The original Java project remains unchanged on `main`; this work lives on `modern-web` under `web/`.

## Run locally
```bash
cd web
npm install
npm run dev
```

## Supabase setup
1. Create a Supabase project.
2. Run `supabase/schema.sql` in the Supabase SQL Editor.
3. Add `VITE_SUPABASE_URL` and `VITE_SUPABASE_ANON_KEY` to a local `.env` file and to your Vercel project environment variables.
4. Enable email/password authentication in Supabase.

The storefront, product catalogue, search, filters, wishlist UI, bag and demo checkout work without Supabase using browser storage. Supabase sign-in and order persistence require the configuration above. Checkout is currently cash-on-delivery/demo only; no real payment is collected.

## Vercel
Import this repository, set the root directory to `web`, and deploy with the default Vite build command `npm run build` and output directory `dist`.
