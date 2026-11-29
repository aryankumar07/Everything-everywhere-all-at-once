-- Seed stock price history. Skips (symbol, price) pairs that already exist, so restarts don't create duplicates.
INSERT INTO stock (id, stock_symbol, price, timestamp)
SELECT gen_random_uuid(), v.symbol, v.price, NOW() - (v.days_ago || ' days')::interval
FROM (VALUES
    ('AAPL',  189, 0), ('AAPL',  185, 1), ('AAPL',  192, 2), ('AAPL',  187, 3), ('AAPL',  183, 4), ('AAPL',  190, 5), ('AAPL',  194, 6), ('AAPL',  186, 7),
    ('GOOGL', 141, 0), ('GOOGL', 138, 1), ('GOOGL', 144, 2), ('GOOGL', 140, 3), ('GOOGL', 136, 4), ('GOOGL', 143, 5), ('GOOGL', 147, 6), ('GOOGL', 139, 7),
    ('MSFT',  415, 0), ('MSFT',  409, 1), ('MSFT',  421, 2), ('MSFT',  412, 3), ('MSFT',  404, 4), ('MSFT',  418, 5), ('MSFT',  426, 6), ('MSFT',  410, 7),
    ('AMZN',  178, 0), ('AMZN',  175, 1), ('AMZN',  182, 2), ('AMZN',  176, 3), ('AMZN',  172, 4), ('AMZN',  180, 5), ('AMZN',  185, 6), ('AMZN',  174, 7),
    ('TSLA',  245, 0), ('TSLA',  238, 1), ('TSLA',  252, 2), ('TSLA',  241, 3), ('TSLA',  230, 4), ('TSLA',  248, 5), ('TSLA',  259, 6), ('TSLA',  236, 7),
    ('NVDA',  875, 0), ('NVDA',  860, 1), ('NVDA',  890, 2), ('NVDA',  868, 3), ('NVDA',  852, 4), ('NVDA',  882, 5), ('NVDA',  901, 6), ('NVDA',  864, 7),
    ('META',  495, 0), ('META',  488, 1), ('META',  503, 2), ('META',  491, 3), ('META',  482, 4), ('META',  499, 5), ('META',  508, 6), ('META',  486, 7),
    ('NFLX',  610, 0), ('NFLX',  598, 1), ('NFLX',  622, 2), ('NFLX',  605, 3), ('NFLX',  591, 4), ('NFLX',  615, 5), ('NFLX',  630, 6), ('NFLX',  601, 7)
) AS v(symbol, price, days_ago)
WHERE NOT EXISTS (
    SELECT 1 FROM stock s WHERE s.stock_symbol = v.symbol AND s.price = v.price
);
