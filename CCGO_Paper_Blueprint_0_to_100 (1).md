# نقشه راه صفر تا صد نگارش مقاله Q1 الگوریتم CCGO (نسخه پیوسته و باینری برای انتخاب ویژگی در داده‌های با ابعاد بالا)

> **هدف این سند:** راهنمای جامع، بخش‌به‌بخش و گام‌به‌گام برای نگارش مقاله بهبود الگوریتم بازی آشوب (**CCGO: Chaotic & Simson-Circumcenter Chaos Game Optimization**) شامل ارزیابی پیوسته روی بنچمارک **IEEE CEC 2022** و نسخه باینری (**BCCGO**) برای **انتخاب ویژگی (Feature Selection)** روی دیتاست‌های استاندارد و با ابعاد بالا (UCI / Microarray High-Dimensional Benchmarks).

---

## نمای کلی ساختار مقاله (Paper Architecture Overview)

| شماره بخش | عنوان انگلیسی (استاندارد Q1) | عنوان فارسی | خروجی‌های بصری (اشکال، جداول و الگوریتم‌ها) | حجم تقریبی |
| :--- | :--- | :--- | :--- | :--- |
| **Front** | Title, Abstract, Keywords & Highlights | عنوان، چکیده، کلیدواژه‌ها و نکات برجسته | ۱ چکیده گرافیکی (Graphical Abstract) + ۴ تا ۵ Bullet در Highlights | ۱ صفحه |
| **Sec. 1** | **Introduction** | مقدمه، شکاف پژوهشی و نوآوری‌ها | **Fig. 1:** نمودار مفهومی چالش‌های CGO و راهکار CCGO | ۲.۵ تا ۳ صفحه |
| **Sec. 2** | **Related Work** | پیشینه پژوهش و مرور ادبیات | **Table 1:** جدول مقایسه‌ای مطالعات پیشین (مزایا/معایب) | ۲ تا ۲.۵ صفحه |
| **Sec. 3** | **Preliminaries** | مبانی نظری و پیش‌نیازها | **Fig. 2:** مثلث سرپینسکی در CGO استاندارد + **Table 2:** جدول ۱۰ نگاشت آشوب | ۲ تا ۲.۵ صفحه |
| **Sec. 4** | **Proposed CCGO Algorithm** | الگوریتم پیشنهادی CCGO | **Fig. 3:** هندسه مرکز دایره محیطی/سیمسون در فضای $D$-بعدی، **Fig. 4:** منحنی نرخ آشوب پویا $r_c(t)=(t/T)^3$ و نگاشت‌های ۱، ۸ و ۹، **Fig. 5:** فلوچارت کامل CCGO، **Alg. 1:** شبه‌کد CCGO | ۴ تا ۵ صفحه |
| **Sec. 5** | **Proposed Binary CCGO for Feature Selection (BCCGO)** | چارچوب باینری BCCGO برای انتخاب ویژگی | **Fig. 6:** معماری پایپ‌لاین Wrapper Feature Selection، **Fig. 7:** منحنی تابع انتقال باینری‌ساز، **Alg. 2:** شبه‌کد BCCGO | ۲.۵ تا ۳ صفحه |
| **Sec. 6** | **Experimental Results on Global Optimization (CEC 2022)** | نتایج آزمایشگاهی بهینه‌سازی پیوسته | **Tables 3–7** (توابع CEC 2022، پارامترها، Ablation نگاشت‌ها و اجزا، مقایسه با رقبا، آزمون ویلکاکسون/فریدمن) + **Figs. 8–12** (تحلیل کیفی ۵ پنله، همگرایی، Boxplot، رتبه فریدمن) | ۶ تا ۸ صفحه |
| **Sec. 7** | **Experimental Results on High-Dimensional Feature Selection** | نتایج آزمایشگاهی انتخاب ویژگی | **Tables 8–12** (مشخصات دیتاست‌های UCI/Microarray، دقت، تعداد ویژگی انتخاب‌شده، Fitness و آزمون آماری) + **Figs. 13–16** (همگرایی FS، نمودار مقایسه دقت و نرخ کاهش ویژگی، Boxplot، پایداری انتخاب ویژگی) | ۵ تا ۶ صفحه |
| **Sec. 8** | **Discussion, Limitations, and Conclusion** | بحث، مزایا/محدودیت‌ها و نتیجه‌گیری | جمع‌بندی تحلیلی + مسیرهای کارهای آینده | ۱.۵ صفحه |

---

## بخش ۰: Front Matter (عنوان، چکیده و Highlights)

### ۰.۱. گزینه‌های پیشنهادی عنوان (Title Options)
1. **گزینه الگوریتم‌محور و جامع (مناسب ژورنال‌های KBS / ESWA / SWEVO):**
   > *CCGO: Enhancing Chaos Game Optimization via $D$-Dimensional Circumcenter Geometry and Cubic-Scheduled Multi-Chaotic Maps for Global Optimization and High-Dimensional Feature Selection*
2. **گزینه ریاضی-کاربردی (مناسب ژورنال‌های Applied Soft Computing / Information Sciences):**
   > *A Simson-Circumcenter and Dynamic Multi-Chaotic Chaos Game Optimizer for Numerical Optimization and Wrapper Feature Selection*

### ۰.۲. ساختار دقیق چکیده (Abstract — حدود ۲۰۰ تا ۲۵۰ کلمه، ۵ جمله کلیدی)
* **جمله ۱ (زمینه و اهمیت):** اهمیت بهینه‌سازی فراابتکاری در حل مسائل پیچیده چندمدی و نقش حیاتی انتخاب ویژگی (Feature Selection) در غلبه بر نفرین ابعاد (Curse of Dimensionality) در دیتاست‌های یادگیری ماشین با ابعاد بالا.
* **جمله ۲ (بیان مسئله در CGO پایه):** الگوریتم Chaos Game Optimization (CGO) به دلیل تولید کاملاً تصادفی بذر چهارم ($Seed_i^4$) در کل فضای جستجو و ضرایب گام گسسته یکنواخت، در ابعاد بالا و توابع مرکب دچار رکود در بهینه‌های محلی (Premature Convergence) و افت بهره‌برداری در تکرارهای پایانی می‌شود.
* **جمله ۳ (روش پیشنهادی CCGO و BCCGO):** معرفی دو مکانیزم کلیدی در CCGO: (۱) **عملگر هندسی مرکز دایره محیطی ($D$-Dimensional Circumcenter / Simson Geometry)** بر پایه مثلث تشکیل‌شده از $(X_i, GB, MG_i)$ به جای جهش کور تصادفی در بذر چهارم، و (۲) **تزریق سه‌گانه نگاشت‌های آشوب (Chebyshev، Singer و Sinusoidal)** با نرخ فعال‌سازی مکعبی پویا $r_c(t) = (t/T)^3$. سپس ارائه نسخه باینری (**BCCGO**) در قالب چارچوب Wrapper برای انتخاب ویژگی.
* **جمله ۴ (آزمایش‌ها):** ارزیابی جامع روی بنچمارک استاندارد **IEEE CEC 2022** در مقایسه با الگوریتم‌های روز (مانند CGO, SFOA, FLA, MGO, PO, ECO, CPO, PLO, AO) به همراه مطالعه حذفی (Ablation Study) و اعمال روی مجموعه متنوعی از دیتاست‌های استاندارد و ابعاد بالای انتخاب ویژگی (UCI و Microarray).
* **جمله ۵ (یافته‌های کمی):** گزارش برتری رتبه آزمون فریدمن، معنی‌داری آماری آزمون ناپارامتریک ویلکاکسون ($\alpha = 0.05$)، دستیابی به دقت طبقه‌بندی بالاتر و نرخ چشمگیر کاهش ابعاد ویژگی‌ها.

### ۰.۳. کلیدواژه‌ها و Highlights (ویژه ژورنال‌های الزویر)
* **Keywords:** `Chaos Game Optimization (CGO)`, `Chaotic Maps`, `Circumcenter Geometric Operator`, `High-Dimensional Feature Selection`, `CEC 2022 Benchmark`, `Metaheuristic Optimization`.
* **Graphical Abstract & Highlights:** ۴ تا ۵ گزاره کوتاه (حداکثر ۸۵ کاراکتر برای هر مورد) شامل معرفی عملگر هندسی دایره محیطی، زمان‌بندی مکعبی چندآشوبی، برتری آماری روی CEC 2022 و کارایی بالا در کاهش ابعاد و افزایش دقت طبقه‌بندی.

---

## بخش ۱: Introduction (مقدمه)

### ۱.۱. سیر منطقی پاراگراف‌ها (قیف معکوس: از کل به جزء)
1. **پاراگراف ۱ — رشد انفجاری ابعاد داده و بهینه‌سازی پیچیده:** چالش مسائل NP-hard در مهندسی و علم داده، پدیده نفرین ابعاد (Curse of Dimensionality) در داده‌های مدرن با صدها یا هزاران ویژگی، و ضرورت انتخاب زیرمجموعه بهینه از ویژگی‌ها برای حذف ویژگی‌های زائد/نویزی، جلوگیری از بیش‌برازش (Overfitting) و کاهش هزینه محاسباتی.
2. **پاراگراف ۲ — جایگاه الگوریتم‌های فراابتکاری (Metaheuristics):** چرا روش‌های جستجوی کامل (Exhaustive Search با فضای $2^D$) و روش‌های گرادیان‌پایه در فضاهای گسسته، غیرمحدب و چندمدی (Multimodal) شکست می‌خورند و چگونه الگوریتم‌های جمعیت‌پایه تعادل بین **اکتشاف (Exploration)** و **بهره‌برداری (Exploitation)** را برقرار می‌کنند.
3. **پاراگراف ۳ — معرفی CGO و قضیه NFL:** اشاره به قضیه *No Free Lunch (Wolpert & Macready, 1997)*؛ معرفی الگوریتم بازی آشوب (CGO - Talatahari & Azizi, 2020) مبتنی بر نظریه فرکتال‌ها و مثلث سرپینسکی و دلایل محبوبیت آن (ساختار بدون پارامتر کنترلی پیچیده و تولید ۴ بذر در هر زیرمثلث).
4. **پاراگراف ۴ — کالبدشکافی دقیق نقاط ضعف CGO استاندارد (Research Gap):**
   * **ضعف اول (بذر چهارم کور):** در CGO اصلی، بذر چهارم از رابطه $Seed_i^{4} = LB + \text{rand} \otimes (UB - LB)$ تولید می‌شود؛ این جهش یکنواخت ۲۵٪ کل بودجه ارزیابی تابع هدف ($FEs$) در هر تکرار را در مراحل میانی و پایانی در نواحی کم‌ارزش فضا هدر می‌دهد.
   * **ضعف دوم (فقدان تنظیم ریزبینانه ارگودیک در فاز پایانی):** سه بذر اول صرفاً با ضرایب تصادفی گسسته $I \in \{1, 2\}$ حول $GB$ و $MG_i$ حرکت می‌کنند که در توابع چرخیده، هیبریدی و مرکب (Hybrid & Composition) باعث گیر افتادن در تله‌های محلی می‌شود.
5. **پاراگراف ۵ — ایده اصلی و مکانیزم‌های پیشنهادی در CCGO:** توضیح شهودی اینکه چگونه جایگزینی بذر چهارم با **مرکز دایره محیطی تعمیم‌یافته در فضای $D$-بعدی** بین سه رأس $(X_i, GB, MG_i)$ اطلاعات هندسی جمعیت را حفظ می‌کند، و چگونه تزریق هدفمند سه نگاشت آشوب متمایز با احتمال افزایشی $(t/T)^3$ بدون تخریب اکتشاف اولیه، بهره‌برداری و فرار از بهینه محلی در نیمه دوم جستجو را تقویت می‌کند.
6. **پاراگراف ۶ — نوآوری‌های مقاله (Main Contributions) به صورت شماره‌گذاری شده:**
   * ارائه الگوریتم بهبودیافته **CCGO** با ترکیب عملگر بازتاب هندسی مرکز دایره محیطی ($D$-Dimensional Circumcenter Reflection) و مکانیزم چندآشوبی زمان‌بندی‌شده مکعبی.
   * انجام تحلیل کیفی ۵ پنله (Landscape, Search History, Trajectory, Average Fitness, Exploration-Exploitation Balance) و مطالعه حذفی جامع (Ablation Study) روی ۱۰ نگاشت آشوب و تک‌تک اجزای الگوریتم.
   * توسعه نسخه باینری **BCCGO** در چارچوب Wrapper Feature Selection و ارزیابی جامع روی دیتاست‌های استاندارد و با ابعاد بالا (UCI و Microarray).
   * راستی‌آزمایی آماری دقیق با آزمون‌های ناپارامتریک **Wilcoxon rank-sum** و **Friedman** روی بنچمارک **IEEE CEC 2022** و مسائل انتخاب ویژگی.
7. **پاراگراف ۷ — سازمان‌دهی ادامه مقاله (Paper Organization).**

### ۱.۲. گرافیک‌های بخش ۱
* **Figure 1 (Conceptual Overview Diagram):** دیاگرام مقایسه‌ای دو ستونی: سمت چپ «ضعف‌های CGO پایه (پرتاب تصادفی بذر ۴ به بیرون ناحیه امیدبخش + رکود حول $GB$)» و سمت راست «راهکار CCGO (تولید بذر ۴ روی مرکز دایره محیطی مثلث $(X_i, GB, MG_i)$ + نوسان آشوبناک کنترل‌شده با $(t/T)^3$)».

---

## بخش ۲: Related Work (مرور ادبیات)

### ۲.۱. زیربخش‌ها
* **2.1. Metaheuristic Optimization and Recent Advances:** دسته‌بندی مختصر فراابتکاری‌ها (تکاملی، ازدحامی، فیزیکی/ریاضی، انسانی) و مرور الگوریتم‌های جدید رقیب که در آزمایش‌ها استفاده می‌شوند (مانند SFOA, CPO, PLO, PO, ECO, MGO, FLA, AO).
* **2.2. Variants and Improvements of Chaos Game Optimization (CGO):** مرور نسخه‌های بهبودیافته اخیر CGO در مقالات ۲۰۲۱ تا ۲۰۲۶ (ترکیب CGO با نگاشت‌های آشوب ثابت، یادگیری مبتنی بر تضاد OBL، هیبریدهای CGO) و تبیین تفاوت بنیادین کار حاضر (زمان‌بندی مکعبی چندآشوبی + هندسه تحلیلی دایره محیطی $D$-بعدی بدون افزودن ارزیابی اضافی تابع هدف).
* **2.3. Metaheuristic-Based Wrapper Feature Selection:** مقایسه رویکردهای Filter، Embedded و Wrapper؛ بررسی چالش فضای جستجوی باینری $\{0,1\}^D$ در داده‌های با ابعاد بالا (مانند داده‌های زیست‌پزشکی، متن و UCI) و مرور جدیدترین روش‌های انتخاب ویژگی فراابتکاری.

### ۲.۲. جداول بخش ۲
* **Table 1 (Summary of Related Studies):** ستون‌ها شامل: `Author (Year)` | `Base Algorithm` | `Enhancement Mechanism` | `Transfer Function / Binary Scheme` | `Benchmark / Datasets` | `Key Limitations Addressed by CCGO`.

---

## بخش ۳: Preliminaries (مبانی و پیش‌نیازها)

### ۳.۱. زیربخش‌ها و فرمول‌ها
* **3.1. Standard Chaos Game Optimization (CGO):**
  * مقداردهی اولیه یکنواخت کاندیداها (Seeds) در فضای جستجو:
    $$X_i^j(0) = LB^j + \text{rand} \cdot (UB^j - LB^j), \quad i=1,\dots,N, \; j=1,\dots,D$$
  * تعریف بهترین جواب سراسری ($GB$) و بردار گروه تصادفی ($MG_i$).
  * تعریف ماتریس چهارگانه ضرایب حرکت $\alpha_1, \alpha_2, \alpha_3, \alpha_4$ (منطبق با خطوط ۱۱۳ تا ۱۲۰ کد `CGO.m` و `CCGO.m`).
  * معادلات تولید ۴ بذر جدید در CGO استاندارد:
    $$Seed_i^1 = X_i + \alpha_i^1 \otimes (\beta_1 \cdot GB - \gamma_1 \cdot MG_i)$$
    $$Seed_i^2 = GB + \alpha_i^2 \otimes (\beta_2 \cdot MG_i - \gamma_2 \cdot X_i)$$
    $$Seed_i^3 = MG_i + \alpha_i^3 \otimes (\beta_3 \cdot GB - \gamma_3 \cdot X_i)$$
    $$Seed_i^4 = LB + \text{rand}(1, D) \otimes (UB - LB)$$
* **3.2. Chaotic Maps in Optimization:**
  * خاصیت ارگودیسیته (Ergodicity)، شبه‌تصادفی بودن معین، غیرخطی بودن و حساسیت به شرایط اولیه ($x_0 = 0.7$).
  * فرمول ریاضی هر ۱۰ نگاشت پیاده‌سازی‌شده در تابع `chaos_map` در فایل `CCGO.m` (شامل: 1. Chebyshev, 2. Circle, 3. Gauss/Mouse, 4. Iterative, 5. Logistic, 6. Piecewise, 7. Sine, 8. Singer, 9. Sinusoidal, 10. Tent).

### ۳.۲. گرافیک‌ها و جداول بخش ۳
* **Figure 2:** نمایش گرافیکی تشکیل فرکتال سرپینسکی و نحوه شکل‌گیری زیرمثلث $(X_i, GB, MG_i)$ در CGO پایه.
* **Table 2:** جدول کامل ۱۰ نگاشت آشوب شامل نام، معادله ریاضی، پارامترها ($a, b, \mu, P$) و بازه مقادیر.

---

## بخش ۴: Proposed CCGO Algorithm (الگوریتم پیشنهادی CCGO) — قلب مقاله

> **نکته کلیدی نگارشی:** تمام معادلات این بخش ۱۰۰٪ منطبق با کد پیاده‌سازی‌شده در [CCGO.m](CCGO.m) تنظیم شده‌اند تا بین متن مقاله، شبه‌کد و نتایج تجربی انطباق کامل برقرار باشد.

### ۴.۱. زیربخش 4.1: Dynamic Cubic-Scheduled Multi-Chaotic Perturbation Strategy
* **انگیزه:** در تکرارهای ابتدایی ($t \ll T$)، ساختار ذاتی مثلثی CGO پراکندگی و اکتشاف کافی ایجاد می‌کند؛ اما با نزدیک شدن جمعیت به هم در تکرارهای میانی و پایانی، ضرایب باینری $I \in \{1, 2\}$ قادر به جستجوی دقیق همسایگی‌های پیچیده نیستند.
* **نرخ فعال‌سازی آشوب مکعبی (Cubic Chaotic Rate):** مطابق خطوط ۸۲ و ۱۲۳ کد [CCGO.m](CCGO.m):
  $$r_c(t) = \left(\frac{t}{T}\right)^3$$
  در هر تکرار برای هر عامل، اگر $\text{rand} < r_c(t)$ باشد، سه دنباله آشوبی مجزا و ناهمبسته در موقعیت‌های مرجع تزریق می‌شوند:
  * $c_1(t)$: **Chebyshev Map** (`map_id = 1`, بازه $[-1, 1]$ — ایجاد جهش‌های دوطرفه و معکوس‌کننده حول $GB$)
  * $c_2(t)$: **Singer Map** (`map_id = 8`, بازه $[0, 1]$ — تنظیم گام ملایم روی $MG_i$)
  * $c_3(t)$: **Sinusoidal Map** (`map_id = 9`, بازه $[0, 1]$ — پالایش محلی نرم روی $GB$ از مبدأ $MG_i$)
* **معادلات به‌روزرسانی بذرهای اول تا سوم در CCGO (خطوط ۱۲۴ تا ۱۳۲ کد):**
  $$Seed_i^1 = \begin{cases} X_i + \alpha_i^1 \otimes \big(I_1 \cdot c_1(t) \cdot GB - I_2 \cdot MG_i\big), & \text{if } \text{rand} < (t/T)^3 \\ X_i + \alpha_i^1 \otimes \big(I_1 \cdot GB - I_2 \cdot MG_i\big), & \text{otherwise} \end{cases}$$
  $$Seed_i^2 = \begin{cases} GB + \alpha_i^2 \otimes \big(I_3 \cdot c_2(t) \cdot MG_i - I_4 \cdot X_i\big), & \text{if } \text{rand} < (t/T)^3 \\ GB + \alpha_i^2 \otimes \big(I_3 \cdot MG_i - I_4 \cdot X_i\big), & \text{otherwise} \end{cases}$$
  $$Seed_i^3 = \begin{cases} MG_i + \alpha_i^3 \otimes \big(I_5 \cdot c_3(t) \cdot GB - I_6 \cdot X_i\big), & \text{if } \text{rand} < (t/T)^3 \\ MG_i + \alpha_i^3 \otimes \big(I_5 \cdot GB - I_6 \cdot X_i\big), & \text{otherwise} \end{cases}$$

### ۴.۲. زیربخش 4.2: $D$-Dimensional Circumcenter Geometric Operator (Simson-Inspired Seed 4)
* **انگیزه:** جایگزینی جهش تصادفی کور $Seed_i^4$ با نقطه‌ای که به طور هندسی از هر سه رأس کلیدی جستجو — یعنی عامل فعلی ($A = X_i$)، بهترین جواب فعلی ($B = GB$) و گروه تصادفی ($C = MG_i$) — **فاصله اقلیدسی یکسانی** دارد (مرکز دایره محیطی مثلث در زیرفضای دوبعدی تولیدشده توسط این سه بردار در $\mathbb{R}^D$).
* **استخراج ریاضی دقیق (منطبق با تابع `simsonReflectD` در خطوط ۳۸۶ تا ۴۰۹ کد [CCGO.m](CCGO.m)):**
  * تعریف بردارهای ضلع در فضای $\mathbb{R}^D$:
    $$\mathbf{u} = B - A = GB - X_i, \qquad \mathbf{v} = C - A = MG_i - X_i$$
  * محاسبه ضرب‌های داخلی (مؤلفه‌های تانسور متریک صفحه مثلث):
    $$a = \langle \mathbf{u}, \mathbf{u} \rangle = \|\mathbf{u}\|_2^2, \qquad b = \langle \mathbf{u}, \mathbf{v} \rangle, \qquad c = \langle \mathbf{v}, \mathbf{v} \rangle = \|\mathbf{v}\|_2^2$$
  * محاسبه دترمینان گرام (Gram Determinant):
    $$\Delta = 2(ac - b^2)$$
  * ضرایب صفحه‌ای مرکز دایره محیطی:
    $$\hat{\alpha} = \frac{c(a - b)}{\Delta}, \qquad \hat{\beta} = \frac{a(c - b)}{\Delta}$$
  * تولید بذر چهارم ($Seed_i^4 = \mathbf{O}$) با شرط پایداری عددی برای حالت هم‌خطی ($|\Delta| \le \varepsilon$):
    $$Seed_i^4 = \begin{cases} A + \hat{\alpha}\mathbf{u} + \hat{\beta}\mathbf{v}, & \text{if } |\Delta| > \varepsilon \\ \dfrac{A + B + C}{3}, & \text{if } |\Delta| \le \varepsilon \text{ (Collinear Fallback to Centroid)} \end{cases}$$
  * مکانیزم محافظت مرزی (`xbound` و بررسی متناهی بودن `isfinite` در خطوط ۱۳۵–۱۴۰ کد): بازگرداندن مؤلفه‌های خارج از مرز به $[LB, UB]$.
  * **تفسیر هندسی برای داوران Q1:** وقتی مثلث $(X_i, GB, MG_i)$ منفرجه (Obtuse) باشد، مرکز دایره محیطی $\mathbf{O}$ به طور طبیعی به بیرون مثلث پرتاب می‌شود (**اکتشاف جهت‌دار هندسی / Geometric Extrapolation**)؛ و زمانی که مثلث حاده و کوچک در اطراف بهینه باشد، $\mathbf{O}$ درون مثلث متمرکز می‌شود (**بهره‌برداری دقیق همگرا**).

### ۴.۳. زیربخش 4.3: Elitist Pool Selection & Algorithm Workflow
* توضیح ادغام جمعیت فعلی ($N$) با $4N$ بذر جدید تولیدشده (استخر $5N$ عضوی در خطوط ۹۱–۱۶۱ کد)، مرتب‌سازی صعودی بر اساس مقدار برازندگی و انتخاب $N$ بذر برتر برای نسل بعد، همراه با شبه‌کد کامل (**Algorithm 1**) و فلوچارت.

### ۴.۴. زیربخش 4.4: Computational Complexity Analysis (تحلیل پیچیدگی زمانی و مکانی)
* **پیچیدگی زمانی (Time Complexity):**
  * مقداردهی اولیه: $\mathcal{O}(N \cdot D)$ + پیش‌محاسبه ۳ دنباله آشوب: $\mathcal{O}(3T)$.
  * حلقه اصلی در هر تکرار ($T$ تکرار): تولید بذرهای ۱ تا ۳ با پیچیدگی $\mathcal{O}(N \cdot D)$ + محاسبه مرکز دایره محیطی (`simsonReflectD` فقط شامل ۳ ضرب داخلی برداری در $\mathbb{R}^D$ بدون نیاز به وارون‌سازی ماتریس) با پیچیدگی $\mathcal{O}(N \cdot D)$ + مرتب‌سازی استخر $5N$ تایی با پیچیدگی $\mathcal{O}(5N \log(5N))$ + ارزیابی تابع هدف $\mathcal{O}(4N \cdot C_{f})$.
  * **جمع کل:** $\mathcal{O}\big(T \cdot (N \cdot D + N \log N + N \cdot C_f)\big)$ که از نظر مرتبه مجانبی (Big-O) **دقیقاً برابر با CGO استاندارد** است و سربار محاسباتی ناچیزی دارد.
* **پیچیدگی مکانی (Space Complexity):** $\mathcal{O}(5N \cdot D) = \mathcal{O}(N \cdot D)$ برای ذخیره استخر توسعه‌یافته بذرها.

### ۴.۵. گرافیک‌ها و الگوریتم‌های بخش ۴
* **Figure 3 (2D/3D Geometric Illustration of Circumcenter Seed 4):** شکل برداری که سه نقطه $A(X_i)$، $B(GB)$ و $C(MG_i)$، بردارهای $\mathbf{u}$ و $\mathbf{v}$، دایره محیطی گذرنده از سه رأس، عمودمنصف‌ها و نقطه مرکز $\mathbf{O} = Seed_i^4$ را در دو حالت مثلث حاده (Exploitation) و منفرجه (Directed Exploration) نشان می‌دهد.
* **Figure 4 (Cubic Chaotic Schedule & Chaotic Trajectories):** شکل ترکیبی شامل (a) نمودار احتمال فعال‌سازی $r_c(t) = (t/T)^3$ بر حسب تکرار، و (b, c, d) توزیع زمانی دنباله‌های Chebyshev، Singer و Sinusoidal در ۵۰۰ تکرار.
* **Figure 5 (Flowchart of CCGO):** فلوچارت استاندارد مهندسی با تفکیک رنگی بلوک‌های نوآورانه CCGO از ساختار پایه CGO.
* **Algorithm 1:** شبه‌کد خط‌به‌خط و استاندارد LaTeX (`algorithm2e` / `algpseudocode`) برای CCGO.

---

## بخش ۵: Proposed Binary CCGO for Feature Selection (BCCGO)

### ۵.۱. زیربخش‌ها و فرمول‌ها
* **5.1. Solution Representation & Binary Mapping (Transfer Function):**
  * نمایش هر زیرمجموعه ویژگی به صورت بردار باینری $\mathbf{b}_i \in \{0, 1\}^D$ که $1$ به معنای انتخاب ویژگی و $0$ به معنای حذف آن است ($D$ تعداد کل ویژگی‌های دیتاست).
  * نگاشت موقعیت پیوسته $X_i^j(t)$ در CCGO به احتمال انتخاب ویژگی توسط **تابع انتقال (Transfer Function)** (مانند خانواده S-shaped / V-shaped یا Bell-shaped بسته به پیاده‌سازی نهایی کد انتخاب ویژگی) و قانون آستانه‌گذاری تصادفی.
* **5.2. Wrapper Fitness Function Formulation:**
  * ترکیب خطای طبقه‌بندی کلسیفایر پایه (معمولاً **KNN** با $K=5$) و نسبت ویژگی‌های انتخاب‌شده:
    $$\text{Fitness}(\mathbf{b}_i) = \alpha \cdot \gamma_R(\mathbf{b}_i) + \beta \cdot \frac{|\mathbf{b}_i|}{D}$$
    که در آن $\gamma_R(\mathbf{b}_i) = 1 - \text{Accuracy}$ نرخ خطای طبقه‌بندی، $|\mathbf{b}_i| = \sum_{j=1}^D b_i^j$ تعداد ویژگی‌های انتخاب‌شده، و به طور استاندارد $\alpha = 0.99$ و $\beta = 1 - \alpha = 0.01$ است.
* **5.3. Complete Wrapper Pipeline & Evaluation Metrics:**
  * پیش‌پردازش داده‌ها (نرمال‌سازی Min-Max به بازه $[0, 1]$ و مدیریت مقادیر گمشده)، تقسیم داده‌ها به مجموعه‌های آموزش و آزمون (Stratified Split یا $k$-Fold Cross-Validation بدون نشت داده)، اجرای بهینه‌ساز BCCGO روی داده آموزش و گزارش معیارهای نهایی روی داده آزمون: **Classification Accuracy, Average Fitness, Best/Worst Fitness, Average Number of Selected Features, Feature Reduction Ratio (%), F1-Score, CPU Time**.

### ۵.۲. گرافیک‌ها و الگوریتم‌های بخش ۵
* **Figure 6 (Wrapper Feature Selection Pipeline with BCCGO):** دیاگرام گردش کار از ورودی دیتاست (UCI / High-Dimensional Microarray) $\rightarrow$ پیش‌پردازش و تقسیم داده $\rightarrow$ حلقه تکرار BCCGO و ارزیابی با KNN $\rightarrow$ استخراج زیرمجموعه ویژگی بهینه $\rightarrow$ ارزیابی نهایی روی مجموعه آزمون.
* **Figure 7:** نمودار تابع انتقال به‌کاررفته برای باینری‌سازی در BCCGO.
* **Algorithm 2:** شبه‌کد کوتاه اختصاصی حلقه Wrapper در BCCGO.

---

## بخش ۶: Experimental Results on Global Optimization (CEC 2022)

### ۶.۱. زیربخش 6.1: Benchmark Functions & Experimental Setup
* معرفی ۱۲ تابع چالش‌برانگیز **IEEE CEC 2022** شامل ۴ خانواده:
  * **Unimodal:** $F_1$ (ارزیابی سرعت همگرایی و بهره‌برداری خالص)
  * **Basic Multimodal:** $F_2 - F_5$ (ارزیابی توانایی فرار از بهینه‌های محلی)
  * **Hybrid Functions:** $F_6 - F_8$ (ارزیابی عملکرد روی زیرمؤلفه‌های ناهمگن)
  * **Composition Functions:** $F_9 - F_{12}$ (سخت‌ترین توابع با چشم‌انداز نامتقارن و چندین قله فریبنده)
* ذکر دقیق تنظیمات عادلانه آزمایش (منطبق با [test_2022.m](test_2022.m) و محیط سخت‌افزاری سیستم): تعداد اجراهای مستقل `Run_number = 30`، اندازه جمعیت و تعداد تکرارها/حداکثر ارزیابی تابع هدف ($MaxFEs$)، مشخصات پردازنده، رم و نسخه MATLAB.

### ۶.۲. زیربخش 6.2: Qualitative Analysis of CCGO vs. CGO
* تحلیل عمیق رفتار جستجوی الگوریتم با استفاده از پلات‌های تولیدشده توسط اسکریپت [Qualitative_Analysis_CEC2022.m](Qualitative_Analysis_CEC2022.m) در ۵ ستون استاندارد Q1:
  1. **(a) 2D Parameter Space Slice:** توپولوژی چشم‌انداز تابع و موقعیت بهینه واقعی $x^*$.
  2. **(b) Search History:** تاریخچه تجمع نقاط جمعیت در طول تکرارها روی خطوط تراز (نشان‌دهنده همگرایی متمرکز CCGO روی ستاره طلایی $x^*$ در مقابل پراکندگی بی‌هدف نقاط CGO به خاطر بذر ۴ تصادفی).
  3. **(c) Trajectory in 1st Dimension:** نوسانات دامنه بلند در تکرارهای ابتدایی و میرایی سریع و پایدار در تکرارهای پایانی (اثبات همگرایی عامل اول و بهترین عامل).
  4. **(d) Average Fitness & Convergence:** افت یکنواخت میانگین برازندگی کل جمعیت که نشان می‌دهد کل جمعیت با هم بهبود می‌یابند.
  5. **(e) Exploration and Exploitation Balance (Hussain et al., 2019 Diversity Metric):** نمایش درصد اکتشاف و بهره‌برداری در طول تکرارها و نقطه تقاطع متعادل در CCGO.

### ۶.۳. زیربخش 6.3: Sensitivity & Ablation Studies (مطالعات حذفی)
* **آزمایش ۱ (انتخاب ترکیب نگاشت آشوب):** مقایسه نسخه پایه CGO با ۱۰ نگاشت آشوب (`CCGO-1` تا `CCGO-10` مطابق خط ۲۱ کد [test_2022.m](test_2022.m)) و توجیه تجربی انتخاب ترکیب Chebyshev + Singer + Sinusoidal و توان مکعبی $(t/T)^3$.
* **آزمایش ۲ (Ablation اجزای الگوریتم — خط ۲۴ کد [test_2022.m](test_2022.m)):** مقایسه چهار نسخه:
  1. `CGO` (نسخه پایه بدون هیچ تغییری)
  2. `CGO-Chaotic` (فقط مکانیزم آشوب پویا، بدون عملگر هندسی دایره محیطی)
  3. `SCGO` (فقط عملگر هندسی دایره محیطی/سیمسون، بدون آشوب)
  4. `CCGO` (`SCGO-Chaotic`: ترکیب کامل هر دو مکانیزم)
  $\leftarrow$ اثبات اینکه اثر هم‌افزایی (Synergy) دو مکانیزم از هر کدام به تنهایی برتر است.

### ۶.۴. زیربخش 6.4: Quantitative Comparison with State-of-the-Art Algorithms
* مقایسه آماری جامع (`Mean`، `Std`، `Best` و رتبه) روی توابع $F_1$ تا $F_{12}$ در برابر الگوریتم‌های استاندارد و مدرن (CGO, SFOA, FLA, MGO, PO, AO, ECO, CPO, PLO و غیره).
* تحلیل تفکیکی عملکرد بر اساس ۴ گروه توابع (Unimodal, Multimodal, Hybrid, Composition).

### ۶.۵. زیربخش 6.5: Convergence Behavior, Boxplot Stability & Statistical Significance
* تحلیل منحنی‌های همگرایی لگاریتمی روی توابع نماینده هر گروه.
* تحلیل پایداری و پراکندگی ۳۰ اجرای مستقل با نمودارهای جعبه‌ای (**Boxplots**).
* گزارش **$p$-values آزمون ناپارامتریک Wilcoxon rank-sum** در سطح معنی‌داری ۵٪ (خلاصه برد/تساوی/باخت: `+/=/-`) و **رتبه‌بندی نهایی آزمون Friedman** به همراه آزمون تعقیبی (Post-hoc Holm/Dunn).
* مقایسه زمان اجرای میانگین (Average Execution Time) برای اثبات کارایی محاسباتی عملگر هندسی نسبت به رقبا.

### ۶.۶. فهرست شکل‌ها و جداول بخش ۶
* **Table 3:** مشخصات ریاضی ۱۲ تابع بنچمارک CEC 2022 (نام، نوع، دامنه $[-100, 100]$، بعد $D$ و مقدار کمینه نظری $F_i^*$).
* **Table 4:** تنظیمات پارامترهای داخلی تمام الگوریتم‌های مقایسه‌ای به همراه مرجع اصلی هر الگوریتم.
* **Table 5:** نتایج مطالعه حذفی (Ablation Study) بین ۴ نسخه (`CGO`, `CGO-Chaotic`, `SCGO`, `CCGO`) و مقایسه نگاشت‌های آشوب.
* **Table 6:** نتایج کمی کامل (`Mean ± Std` و `Rank`) روی CEC 2022 (مقادیر برتر با فونت **Bold**).
* **Table 7:** نتایج آزمون ویلکاکسون ($p$-values و خلاصه `W/T/L`) و میانگین رتبه فریدمن + زمان اجرا.
* **Figure 8:** نمودار تحلیل کیفی ۵ پنله برای CCGO و CGO روی توابع نماینده از هر خانواده (خروجی مستقیم [Qualitative_Analysis_CEC2022.m](Qualitative_Analysis_CEC2022.m)).
* **Figure 9:** نمودار میله‌ای/راداری مقایسه رتبه فریدمن در مطالعه حذفی (Ablation Study).
* **Figure 10:** شبکه ۱۲ تایی ($3 \times 4$) منحنی‌های همگرایی میانگین روی توابع $F_1 - F_{12}$ در مقیاس لگاریتمی.
* **Figure 11:** شبکه نمودارهای جعبه‌ای (Boxplots) برای ۳۰ اجرای مستقل روی توابع CEC 2022.
* **Figure 12:** نمودار رتبه کلی فریدمن (Friedman Mean Rank Bar / CD Diagram) بین کل الگوریتم‌های رقیب.

---

## بخش ۷: Experimental Results on High-Dimensional Feature Selection

### ۷.۱. زیربخش‌ها
* **7.1. Benchmark Datasets & Experimental Protocol:**
  * معرفی مجموعه دیتاست‌های استاندارد انتخاب ویژگی در سه مقیاس ابعادی: **ابعاد کم/متوسط** (دیتاست‌های کلاسیک UCI)، **ابعاد بالا** (صدها ویژگی) و **ابعاد بسیار بالا / ریزآرایه ژنی (Microarray Biomedical Datasets)** با هزاران ویژگی و نمونه کم (Small-Sample High-Dimension) که سخت‌ترین چالش برای الگوریتم‌های انتخاب ویژگی است.
  * بیان پروتکل ارزیابی منصفانه: تعداد اجراهای مستقل (مثلاً ۲۰ یا ۳۰ بار)، تنظیمات کلسیفایر KNN ($K=5$)، ضرایب تابع هدف ($\alpha=0.99, \beta=0.01$) و الگوریتم‌های باینری رقیب (BCGO, BSFOA, BPO, BMGO, BHHO, BAO, BFLA و غیره).
* **7.2. Evaluation of Fitness, Classification Accuracy, and Feature Reduction:**
  * تحلیل هم‌زمان ۴ معیار کلیدی بین BCCGO و نسخه‌های باینری سایر الگوریتم‌ها:
    1. میانگین، بهترین و انحراف معیار مقدار تابع هدف (**Mean / Best / Std Fitness**)
    2. میانگین و انحراف معیار دقت طبقه‌بندی روی داده آزمون (**Test Classification Accuracy**)
    3. میانگین تعداد ویژگی‌های انتخاب‌شده و درصد کاهش ابعاد (**Feature Reduction Ratio %**)
    4. زمان محاسباتی (**Computational Time**)
* **7.3. Scalability Analysis on High-Dimensional Datasets:**
  * تحلیل اختصاصی رفتار BCCGO هنگام افزایش ابعاد از چند ده ویژگی به چند هزار ویژگی: چرا عملگر هندسی مرکز دایره محیطی در فضاهای با ابعاد بسیار بالا مانع از پراکندگی بی‌هدف بردار موقعیت می‌شود و با تعداد ویژگی بسیار کمتر، دقت طبقه‌بندی بالاتری ایجاد می‌کند.
* **7.4. Statistical Validation & Comparison with State-of-the-Art FS Methods:**
  * اجرای آزمون ناپارامتریک **Wilcoxon rank-sum** و رتبه‌بندی **Friedman** روی نتایج Fitness و Accuracy در تمامی دیتاست‌ها و مقایسه با نتایج گزارش‌شده در مقالات معتبر ۲۰۲۳–۲۰۲۶.

### ۷.۲. فهرست شکل‌ها و جداول بخش ۷
* **Table 8:** جدول مشخصات دیتاست‌های انتخاب ویژگی (نام دیتاست، تعداد نمونه‌ها `#Instances`، تعداد ویژگی‌ها `#Features`، تعداد کلاس‌ها `#Classes` و دسته‌بندی ابعادی/حوزه داده).
* **Table 9:** مقایسه میانگین و انحراف معیار **Fitness** الگوریتم BCCGO با رقبا روی تمام دیتاست‌ها.
* **Table 10:** مقایسه میانگین و انحراف معیار **Classification Accuracy (%)** روی تمام دیتاست‌ها.
* **Table 11:** مقایسه میانگین **تعداد ویژگی‌های انتخاب‌شده (Selected Features)** و **درصد کاهش ویژگی‌ها (Reduction %)** در کنار زمان اجرا.
* **Table 12:** نتایج آزمون آماری Wilcoxon (`+/=/-`) و میانگین رتبه Friedman در بخش انتخاب ویژگی + مقایسه با مقالات اخیر.
* **Figure 13:** منحنی‌های همگرایی تابع برازندگی انتخاب ویژگی روی دیتاست‌های نماینده با ابعاد متوسط و بالا.
* **Figure 14:** نمودار مقایسه‌ای دوبعدی/میله‌ای برای نمایش هم‌زمان «دقت طبقه‌بندی بالاتر + نرخ کاهش ویژگی بیشتر» توسط BCCGO.
* **Figure 15:** نمودارهای جعبه‌ای (Boxplots) دقت طبقه‌بندی در ۳۰ اجرای مستقل برای نمایش پایداری بالا و واریانس پایین BCCGO.
* **Figure 16:** نمودار میله‌ای/راداری رتبه کلی فریدمن الگوریتم‌های باینری در معیارهای Accuracy، Fitness و Feature Reduction.

---

## بخش ۸: Discussion, Limitations, and Conclusion (بحث و نتیجه‌گیری)

### ۸.۱. زیربخش 8.1: In-Depth Discussion (Pros & Limitations)
* **چرا CCGO و BCCGO موفق عمل می‌کنند؟** جمع‌بندی تحلیلی نقش مکمل عملگر هندسی مرکز دایره محیطی (هدایت برداری بدون نیاز به گرادیان و جلوگیری از هدررفت ۲۵٪ ارزیابی‌های تابع هدف در بذر چهارم) در کنار نوسانات ارگودیک مکعبی $(t/T)^3$ در باز کردن قفل بهینه‌های محلی مرکب و زیرفضاهای افزونه ویژگی.
* **شفافیت علمی در بیان محدودیت‌ها (مورد توجه داوران Q1):**
  1. طبق قضیه *No Free Lunch*، هیچ الگوریتمی روی ۱۰۰٪ مسائل بهینه‌سازی و تمام توزیع‌های داده برتر مطلق نیست.
  2. به دلیل ساختار ذاتی CGO و CCGO که در هر تکرار به ازای هر عامل ۴ بذر جدید ارزیابی می‌کند ($4N$ ارزیابی در هر تکرار)، مقایسه با سایر الگوریتم‌ها حتماً باید بر مبنای بودجه یکسان ارزیابی تابع هدف ($MaxFEs$) تنظیم شود.
  3. در حالت نادر هم‌خطی کامل سه بردار ($X_i, GB, MG_i$)، مخرج دترمینان گرام دایره محیطی به صفر میل می‌کند که با مکانیزم جایگزینی مرکز ثقل مثلث ($(A+B+C)/3$) به طور کامل مهار شده است.

### ۸.۲. زیربخش 8.2: Conclusion and Future Work
* خلاصه یک‌پاراگرافی دستاوردها و اعداد کلیدی بهبود در هر دو فاز پیوسته (CEC 2022) و باینری (High-Dimensional Feature Selection).
* **پیشنهادهای مشخص برای کارهای آینده:**
  * توسعه نسخه چندهدفه (**MOCCGO**) مبتنی بر غلبه پارتو (Pareto Dominance) برای بهینه‌سازی هم‌زمان خطای طبقه‌بندی و تعداد ویژگی‌ها بدون نیاز به وزن‌های ثابت $\alpha, \beta$.
  * بررسی توابع انتقال تطبیقی زمان‌متغیر (Adaptive Time-Varying S/V/Bell-Shaped Transfer Functions) و ترکیب با فیلترهای اطلاعات متقابل (Mutual Information) برای داده‌های فوق‌ابعاد بالا (Ultra-High-Dimensional Genomics).
  * به‌کارگیری CCGO در بهینه‌سازی ابرپارامترهای مدل‌های یادگیری عمیق و مسائل طراحی مهندسی مقید.

---

## پیوست کنترلی پیش از شروع نگارش (Pre-Writing Checklist)

1. **تثبیت نام نهایی الگوریتم در کل مقاله:** یکسان‌سازی نام بین کد و متن (**CCGO** برای نسخه پیوسته و **BCCGO** برای نسخه باینری انتخاب ویژگی).
2. **یکسان‌سازی بودجه محاسباتی ($MaxFEs$):** چون CCGO و CGO در هر تکرار $4 \times N$ بار تابع هدف را صدا می‌زنند، در بخش Experimental Setup صراحتاً ذکر شود که مقایسه بر مبنای بودجه یکسان $MaxFEs$ تنظیم شده است.
3. **فرمت گرافیک‌ها:** تمام پلات‌های MATLAB با کیفیت برداری (`.pdf` / `.eps`) یا `.png` با دقت `300–600 DPI` و پالت رنگی یکدست (مثلاً CCGO/BCCGO همیشه با رنگ قرمز تیره و خط ضخیم‌تر در تمام نمودارهای مقاله) خروجی گرفته شوند.
