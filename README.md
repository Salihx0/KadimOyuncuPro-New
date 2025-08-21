KadimOyuncu-Pro
Kapsamlı oyuncu istatistikleri ve yönetim eklentisi.

📦 Genel Bilgiler
Eklenti Adı: KadimOyuncu-Pro

Yazar: ByNeels - Burak KAYA

Versiyon: 1.6.0-SNAPSHOT

Ana Sınıf: me.kadim.KadimPlugin

🔗 Bağımlılıklar (Dependencies)
Bu eklentinin çalışabilmesi için sunucunuzda aşağıdaki eklentilerin yüklü olması gerekmektedir:

ProtocolLib: Oyuncuların net istemci sürümünü tespit etmek için zorunludur.

PlaceholderAPI: Eklentinin yer tutucularının çalışması için zorunludur.

🔌 Yer Tutucular (Placeholders)
Yer Tutucu	Açıklama
%kplus_kd%	Oyuncunun KD oranı
%kplus_kills%	Oyuncunun toplam öldürme sayısı
%kplus_deaths%	Oyuncunun toplam ölüm sayısı
%kplus_kd_level_bar%	KD oranına göre ilerleme çubuğu
%kplus_kd_stars%	KD oranına göre yıldızlı değerlendirme
%kplus_kd_color%	KD oranına göre renk kodu
%kplus_playtime_total%	Toplam aktiflik süresi
%kplus_playtime_daily%	Günlük aktiflik süresi
%kplus_playtime_weekly%	Haftalık aktiflik süresi
%kplus_playtime_monthly%	Aylık aktiflik süresi
%kplus_client_version%	Oyuncunun sunucuya bağlandığı net Minecraft sürümü (örn: 1.20.1)
%kplus_top_overall_kd_X%	Genel KD sıralamasında X. oyuncunun adı
%kplus_top_overall_kdscore_X%	Genel KD sıralamasında X. oyuncunun KD oranı
%kplus_top_playtime_total_X%	Genel aktiflik süresi sıralamasında X. sıradaki oyuncunun adı
%kplus_top_playtime_total_score_X%	Genel aktiflik süresi sıralamasında X. sıradaki oyuncunun süresi

E-Tablolar'a aktar
⚙️ Komutlar
Komut	Açıklama	Yetki
/kd [oyuncuAdı]	Belirtilen oyuncunun veya kendi KD'sini gösterir	kadimoyuncuplus.kd.use
/kdo <...>	KD ile ilgili alt komutları gösterir	kadimoyuncuplus.kdo.use
/kdo top	En iyi KD oyuncularını sıralar	kadimoyuncuplus.kdo.top
/kdo reset <oyuncuAdı>	Oyuncunun KD verilerini sıfırlar	kadimoyuncuplus.kdo.reset
/kplus reload	Eklentiyi yeniden yükler	kadimoyuncuplus.admin
/kopro client <oyuncuAdı>	Oyuncunun net istemci sürümünü gösterir	kadimoyuncu.admin.client

E-Tablolar'a aktar
🔑 Yetkilendirmeler (Permissions)
Tüm yetkiler kadimoyuncuplus. veya kadimoyuncu. ön eki ile başlar.

Yetki	Açıklama	Varsayılan
kadimoyuncuplus.admin	/kplus ve reload işlemleri	op
kadimoyuncuplus.kd.use	/kd komutunu kullanma izni	true
kadimoyuncuplus.kdo.top	/kdo top komutunu kullanma izni	true
kadimoyuncu.admin.client	/kopro client komutunu kullanma izni	op
...	(diğer tüm yetkiler plugin.yml'de)	

E-Tablolar'a aktar
💾 Kalıcı Veri (data.yml)
Veriler şurada saklanır: plugins/KadimOyuncu-Pro/data.yml

YAML

players:
  uuid:
    name: OyuncuAdı
    client_version: 1.20.1
    kills: 10
    deaths: 3
    daily:
      YYYY-MM-DD:
        kills: 5
        deaths: 2
    weekly:
      YYYY-ww:
        kills: 12
        deaths: 5
    monthly:
      YYYY-MM:
        kills: 25
        deaths: 10
    playtime:
      total: 36000
      daily:
        YYYY-MM-DD: 7200
      weekly:
        YYYY-ww: 25200
      monthly:
        YYYY-MM: 108000