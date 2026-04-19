#!/bin/bash

docker build -t postgres/los_pollos_hermanos .
docker run --name los_pollos_hermanos-db -p 5432:5432 -d postgres/los_pollos_hermanos
