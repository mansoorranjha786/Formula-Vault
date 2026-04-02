INSERT INTO clients (id, name, phone, hair_type_notes, created_at, updated_at)
VALUES (1, 'Sophia Laurent', '555-0101',
        'Fine, naturally dark brown. Prone to brassiness. Sensitive scalp - patch test required.', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP),
       (2, 'Marcus Chen', '555-0102',
        'Thick, coarse black hair. Virgin hair, never chemically treated. Very resistant to lift.', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP),
       (3, 'Aria Blackwell', '555-0103',
        'Medium density, wavy. Previously bleached - some porosity issues on mid-lengths and ends.', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP);

INSERT INTO formulas (id, client_id, formula_date, primary_stylist, products_used, mixing_ratios, processing_time,
                      notes, created_at, updated_at)
VALUES (1, 1, '2024-06-15', 'Elena Vasquez', 'Wella Koleston 6/0,Wella Koleston 7/1,Welloxon Perfect 20vol', '1:1:2',
        '35 minutes', 'Base color refresh. Applied root to ends. Good gray coverage achieved.', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP),
       (2, 1, '2024-09-20', 'Elena Vasquez',
        'Schwarzkopf Igora Royal 5-1,Schwarzkopf Igora Royal 6-12,IGORA Developer 30vol', '2:1:3', '40 minutes',
        'Transition to ash tones for autumn. Client loved the cool result.', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
       (3, 2, '2024-08-10', 'James Thornton',
        'Pravana ChromaSilk Vivids Blue,Pravana ChromaSilk Vivids Violet,Pravana ChromaSilk Lightener', '3:1:0',
        '45 minutes', 'First session: full head bleach with Olaplex No.1 added. Lifted to level 8.', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP),
       (4, 3, '2024-07-05', 'Elena Vasquez',
        'Pulp Riot Faction8 7-3,Pulp Riot Faction8 8-0,Pulp Riot Developer 20vol,Olaplex No.1', '1:1:2:0.5ml per 30g',
        '30 minutes', 'Color correction from previous orange bleach job. Toned down successfully.', CURRENT_TIMESTAMP,
        CURRENT_TIMESTAMP);

ALTER TABLE clients
    ALTER COLUMN id RESTART WITH 100;
ALTER TABLE formulas
    ALTER COLUMN id RESTART WITH 100;