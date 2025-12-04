CREATE TABLE IF NOT EXISTS product_metadata (
  product_id TEXT PRIMARY KEY,
  category TEXT,
  brand TEXT
);

CREATE TABLE IF NOT EXISTS shopper_shelf (
  shopper_id TEXT NOT NULL,
  product_id TEXT NOT NULL,
  relevancy_score DOUBLE PRECISION NOT NULL,
  inserted_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
  PRIMARY KEY (shopper_id, product_id)
);
CREATE INDEX IF NOT EXISTS idx_shopper_shelf_shop ON shopper_shelf (shopper_id, relevancy_score DESC);
CREATE INDEX IF NOT EXISTS idx_product_metadata_cat_brand ON product_metadata (category, brand);
