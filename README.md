# LAB 15 – Analyse Dynamique Android : Inspection TLS/HTTPS et Gestion du SSL Pinning

## 📖 Description

Ce laboratoire a pour objectif d'apprendre à analyser le trafic HTTPS d'une application Android en utilisant des outils d'instrumentation dynamique comme **Frida** et **Objection**, ainsi qu'un proxy d'interception tel que **Burp Suite** ou **mitmproxy**.

Vous découvrirez comment :

- Configurer un environnement d'analyse Android.
- Intercepter le trafic HTTPS.
- Comprendre les mécanismes de SSL Pinning.
- Neutraliser le SSL Pinning via des hooks Java et natifs.
- Capturer et analyser le trafic réseau déchiffré.

> ⚠️ **Avertissement éthique**
>
> Les techniques présentées dans ce laboratoire doivent être utilisées uniquement dans un cadre légal, pédagogique ou lors d'audits autorisés.

---

## 🎯 Objectifs

À l'issue de ce laboratoire, vous serez capable de :

- Installer et configurer Frida sur Android.
- Mettre en place un proxy TLS.
- Installer un certificat CA sur un appareil Android.
- Identifier les mécanismes de SSL Pinning.
- Contourner le SSL Pinning Java et natif.
- Capturer et analyser le trafic HTTPS.

---

## 🛠️ Prérequis

### Logiciels

- Python 3.8+
- Frida & Frida Tools
- Android Platform Tools (ADB)
- Burp Suite ou mitmproxy
- Frida Server (version identique au client)

### Matériel

- Appareil Android 8+ ou émulateur
- Câble USB
- Débogage USB activé

---

## 📚 Technologies étudiées

| Technologie | Utilisation |
|------------|------------|
| Frida | Instrumentation dynamique |
| ADB | Communication avec Android |
| Burp Suite | Interception du trafic HTTPS |
| mitmproxy | Proxy TLS alternatif |
| Conscrypt | Gestion TLS Android |
| OkHttp | Bibliothèque réseau Android |
| WebView | Navigation embarquée |
| OpenSSL / BoringSSL | Implémentations TLS natives |

---

## 📂 Contenu du laboratoire

### 1. Installation de Frida

- Installation de Frida et Frida Tools
- Vérification des versions
- Validation de l'environnement Python

### 2. Configuration de l'appareil Android

- Activation du Débogage USB
- Installation de Frida Server
- Vérification de la communication USB
- Configuration des ports Frida

### 3. Mise en place du Proxy HTTPS

#### Burp Suite

- Configuration du proxy
- Installation du certificat CA
- Vérification du trafic intercepté

#### mitmproxy

- Configuration du service
- Installation du certificat
- Validation des connexions TLS

### 4. Analyse TLS/HTTPS

- Compréhension de la chaîne de confiance
- Vérification des certificats
- Détection du SSL Pinning

### 5. Bypass SSL Pinning (Java)

Le laboratoire couvre les mécanismes suivants :

#### SSLContext

- Hook de `SSLContext.init()`
- Injection d'un TrustManager permissif

#### X509TrustManager

- Neutralisation des vérifications de certificats

#### Conscrypt

- Hook de `TrustManagerImpl`
- Bypass des contrôles Android modernes

#### OkHttp

- Désactivation de `CertificatePinner`

#### WebView

- Gestion de `onReceivedSslError()`

### 6. Bypass SSL Pinning Natif

Analyse des bibliothèques :

- BoringSSL
- OpenSSL
- Bibliothèques propriétaires

Techniques :

- Traçage des fonctions TLS
- Hook des vérifications de certificats
- Modification des retours de validation

### 7. Validation

- Vérification du trafic HTTPS déchiffré
- Analyse des requêtes interceptées
- Contrôle des journaux Frida

---

## 🔍 Scénarios étudiés

### Application utilisant uniquement OkHttp

- Analyse du Certificate Pinning
- Neutralisation ciblée

### Application utilisant Conscrypt

- Bypass des vérifications système Android

### Application WebView

- Gestion des erreurs SSL

### Application avec Pinning Natif

- Analyse OpenSSL/BoringSSL
- Hook des fonctions natives

---

## 📋 Checklist de validation

- [ ] Frida installé correctement
- [ ] Frida Server opérationnel
- [ ] Appareil détecté via ADB
- [ ] Proxy HTTPS fonctionnel
- [ ] Certificat CA installé
- [ ] Trafic HTTPS visible dans le proxy
- [ ] Hooks Java actifs
- [ ] Hooks natifs actifs (si nécessaire)
- [ ] Requêtes HTTPS interceptées avec succès

---

## 🐞 Dépannage

### Frida ne se connecte pas

- Vérifier `adb devices`
- Vérifier que `frida-server` est démarré
- Contrôler les versions client/serveur

### Aucun trafic visible

- Vérifier le proxy
- Vérifier le certificat CA
- Contrôler les règles réseau Android

### Crash au lancement

- Utiliser le mode Attach plutôt que Spawn
- Tester les hooks individuellement

### SSL Pinning toujours actif

- Vérifier la présence d'OkHttp
- Vérifier Conscrypt
- Rechercher des bibliothèques natives

---

## 🎓 Compétences acquises

- Analyse dynamique Android
- Instrumentation avec Frida
- Interception TLS/HTTPS
- Compréhension du SSL Pinning
- Débogage réseau mobile
- Analyse de bibliothèques Java et natives

---

## 📁 Livrables recommandés

- Captures d'écran des commandes Frida
- Journal des hooks actifs
- Capture du trafic HTTPS intercepté
- Scripts utilisés pour le bypass
- Rapport d'analyse

---

## ⚖️ Cadre légal

Ces techniques sont destinées à :

- L'apprentissage de la sécurité mobile
- Les laboratoires pédagogiques
- Les audits autorisés
- La recherche en cybersécurité

Toute utilisation non autorisée sur des applications ou systèmes tiers est interdite.

---

## 👨‍💻 Auteur

Laboratoire de formation en sécurité Android – Analyse dynamique, inspection TLS et gestion du SSL Pinning.
