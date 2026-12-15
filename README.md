# Посібник виживання UA (демо)

![](assets/banner.png)

<p align="center">
  <a href="https://github.com/ares1bat/SurvivalManual-UA/releases/tag/v0.3.1"><img alt="Release v0.3.1" src="https://img.shields.io/badge/release-v0.3.1%20(504)-EA9A32?style=for-the-badge&logo=android&logoColor=white&labelColor=0A0602"></a>
  <img alt="Offline" src="https://img.shields.io/badge/offline-100%25-89827D?style=for-the-badge&labelColor=0A0602">
  <img alt="No telemetry" src="https://img.shields.io/badge/telemetry-none-89827D?style=for-the-badge&labelColor=0A0602">
  <a href="COPYING"><img alt="GPL-3.0" src="https://img.shields.io/badge/license-GPL--3.0-89827D?style=for-the-badge&labelColor=0A0602"></a>
  <a href="https://t.me/Ares160ombr"><img alt="Telegram" src="https://img.shields.io/badge/Telegram-@Ares160ombr-BF0201?style=for-the-badge&logo=telegram&logoColor=white&labelColor=0A0602"></a>
</p>

> **📱 «Арес. Посібник виживання»** — основна лінія застосунку проєкту [«Арес»](https://github.com/ares1bat). Актуальна версія — **[v0.3.1](https://github.com/ares1bat/SurvivalManual-UA/releases/tag/v0.3.1)** (23 розділи, офлайн-інструменти, mesh-чат PoC). *Offline Android field survival guide, part of Project Ares.*
>
> **Зміст:** [Розділи](#розділи-демо) · [Дизайн](#дизайн) · [Що нового](#що-нового-у-v03-ares) · [CHANGELOG](CHANGELOG.md) · [Політика конфіденційності](PRIVACY_POLICY.md) · [База знань](https://github.com/ares1bat/ares-docs) · [Сайт](https://ares1bat.github.io/ares-160-ombr/)



Офлайн-посібник з виживання для Android, **адаптований до реалій війни в Україні** й українською мовою. Працює без інтернету — під час блекауту, у полі чи за відсутності зв'язку.

> ⚠️ **Це демо-версія (v0.3.1).** Інформація має **довідковий характер** і **не замінює** статути, настанови та накази ЗСУ, рекомендації ДСНС і МОЗ та практичне навчання з інструктором.

Це форк відкритого застосунку [ligi/SurvivalManual](https://github.com/ligi/SurvivalManual) (GPL-3.0), що базується на публічному польовому статуті Армії США [FM 3-05.70 (FM 21-76)](https://fas.org/irp/doddir/army/fm3-05-70.pdf).

## Розділи демо

23 розділи (v0.3.1): Вступ · Перші 60 секунд · Проєкт «Арес» · Домедична допомога (MARCH) · Безпека від дронів · РХБ-захист · Цифрова безпека у війні · Евакуація · Дисципліна зв'язку · Спека · Погода та небезпеки · Мінна небезпека · Укриття в полі · Повітряна тривога й обстріли · Холод і зима · Вода · Вогонь · Орієнтування без GPS · Сигнали · Психологія і стрес · Блекаут · Тривожна валіза · Джерела та ліцензія.

Плюс розділ **«Інструменти»** (офлайн): таймер турнікета, метроном СЛР, картки, калькулятор UTM, чеклісти, mesh-чат PoC.

Оригінальні розділи про пустелю, тропіки, море, їжу, рослини, тварин, маскування тощо в демо не включено — вони можуть з'явитися в наступних версіях.

## Дизайн

Національні кольори: синій `#0057B7`, жовтий `#FFD700`. Інтерфейс — українською.

## Що нового у v0.3-ares

- **Інструменти (100% офлайн):** таймер турнікета, метроном СЛР (~110 уд/хв), картки (азбука Морзе, радіоалфавіт НАТО, шкала Бофорта, сигнали лиха), калькулятор UTM, чеклісти готовності (дім / валіза / авто / позиція)
- **Mesh-чат PoC:** офлайн Bluetooth-чат між спарованими пристроями + швидкі статуси (OK / ПОРАНЕНИЙ / SOS / БК закінчується)
- Нові розділи: «Перші 60 секунд», РХБ-захист, цифрова безпека у війні, евакуація, дисципліна зв'язку, спека; доповнення Medicine/Blackout/AirRaid/Psychology
- План розвитку: `PLAN-v0.2.md`, ресерч офлайн-екосистеми: `RESEARCH-OFFLINE-WAR.md`

## Встановлення APK (Android 5.0+)

1. Завантажте `.apk` зі сторінки [Releases](https://github.com/ares1bat/SurvivalManual-UA/releases).
2. Перевірте контрольну суму SHA-256 (вона вказана в описі релізу).
3. Відкрийте файл на телефоні; за потреби дозвольте «Встановлення з невідомих джерел» для вашого файлового менеджера чи браузера.
4. Це **debug-збірка** (підписана тестовим ключем), призначена для демонстрації.

## Збірка з вихідного коду

```
./gradlew assembleDebug
```

Потрібні JDK 17 та Android SDK (platform 34). Контент — у `android/src/main/assets/md`.

## Ліцензія

GNU GPL v3 (див. `COPYING`). Оригінальний код і контент — © ligi та спільнота SurvivalManual; текст ґрунтується на FM 3-05.70.

### Original license notice

THIS SOFTWARE IS PROVIDED "AS IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING,
BUT NOT LIMITED TO, THE IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE FOR ANY DIRECT,
INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO,
PROCUREMENT OF SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION)
HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY, OR TORT
(INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE,
EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.

