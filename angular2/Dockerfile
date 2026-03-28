FROM nginx:alpine
COPY dist/angular2/browser/ /usr/share/nginx/html/
COPY nginx.conf.template /etc/nginx/templates/default.conf.template
EXPOSE 80

#CMD ["/bin/sh", "-c", "envsubst '${BACKEND_URL}' < /etc/nginx/conf.d/default.conf.template > /etc/nginx/conf.d/default.conf && exec nginx -g 'daemon off;'"]
#to do recznego podmieniania zmiennych srodowiskowych, nietrzeba tego robic od wersji 1.19

