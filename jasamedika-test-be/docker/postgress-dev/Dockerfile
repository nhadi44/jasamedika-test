FROM postgres:16

ENV POSTGRES_DB=hrdb
ENV POSTGRES_USER=hruser
ENV POSTGRES_PASSWORD=hrpass

COPY init.sql /docker-entrypoint-initdb.d/
