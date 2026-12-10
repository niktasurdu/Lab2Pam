package com.example.lab2pam.data

import androidx.compose.runtime.mutableStateListOf
import com.example.lab2pam.model.Doctor
import com.example.lab2pam.model.HealthService

data class BookedAppointment(
    val id: String,
    val doctor: Doctor,
    val date: String,
    val time: String
)

data class ChatThread(
    val doctor: Doctor,
    var lastMessage: String,
    var timestamp: String
)

object Repository {
    val healthServices = listOf(
        HealthService("tooth", "Stomatologie", "Tooth", "Стоматология", "tooth"),
        HealthService("eye", "Oftalmologie", "Eye", "Офтальмология", "eye"),
        HealthService("lungs", "Pediatrie", "Kids", "Педиатрия", "lungs"),
        HealthService("ear", "ORL", "ENT", "ЛОР", "ear"),
        HealthService("heart", "Cardiologie", "Heart", "Кардиология", "heart"),
        HealthService("brain", "Neurologie", "Neuro", "Неврология", "brain"),
        HealthService("skin", "Dermatologie", "Skin", "Дерматология", "skin"),
        HealthService("bones", "Ortopedie", "Bones", "Ортопедия", "bones"),
        HealthService("hormone", "Endocrinologie", "Hormones", "Эндокринология", "hormone"),
        HealthService("stomach", "Gastroenterologie", "Stomach", "Гастроэнтерология", "stomach"),
        HealthService("kidney", "Urologie", "Urology", "Урология", "kidney"),
        HealthService("mind", "Psihiatrie", "Mind", "Психиатрия", "mind")
    )

    val doctors = mutableStateListOf(
        Doctor(
            id = "1",
            name = "Dr. Richar Kandowen",
            specialtyRo = "Specialist Copii",
            specialtyEn = "Child Specialist",
            specialtyRu = "Детский специалист",
            clinicRo = "IMSP Institutul Mamei și Copilului, Chișinău",
            clinicEn = "Mother and Child Institute, Chisinau",
            clinicRu = "Институт матери и ребенка, Кишинев",
            priceMdl = 800.0,
            rating = 4.9,
            distance = "317m",
            imageUrl = "https://images.unsplash.com/photo-1537368910025-700350fe46c7?w=400",
            descriptionRo = "Dr. Richar Kandowen are o experiență vastă în pediatrie și îngrijirea sănătății copiilor, oferind consultații detaliate și tratamente moderne în Chișinău.",
            descriptionEn = "Dr. Richar Kandowen has extensive experience in pediatrics and child healthcare, offering detailed consultations and modern treatments in Chisinau.",
            descriptionRu = "Др. Ричар Кандовен имеет большой опыт в педиатрии и детском здравоохранении, предлагая детальные консультации и современное лечение в Кишиневе.",
            workingDaysRo = listOf("Luni", "Marți", "Joi"),
            workingDaysEn = listOf("Mon", "Tue", "Thu"),
            workingDaysRu = listOf("Пн", "Вт", "Чт"),
            workingHours = listOf("09:00", "10:30", "12:00", "15:00"),
            phoneNumber = "+373 22 55 12 34",
            chatResponsesRo = listOf(
                "Bună ziua! Cu ce simptome se confruntă copilul dumneavoastră?",
                "Vă recomand să veniți cu rezultatele ultimelor analize la consultație.",
                "Programarea a fost înregistrată cu succes. Vă așteptăm la IMSP Institutul Mamei și Copilului.",
                "Pentru febră la copii, asigurați-vă că hidratați corespunzător micuțul.",
                "Ne vedem la ora stabilită. O zi frumoasă!"
            ),
            chatResponsesEn = listOf(
                "Hello! What symptoms is your child experiencing?",
                "I recommend bringing the latest test results to the consultation.",
                "Your appointment has been successfully booked. We look forward to seeing you.",
                "For fever in children, make sure to keep the little one well hydrated.",
                "See you at the scheduled time. Have a nice day!"
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Какие симптомы у вашего ребенка?",
                "Рекомендую принести на консультацию результаты последних анализов.",
                "Ваша запись успешно оформлена. Ждем вас в Институте матери и ребенка.",
                "При температуре у детей следите за достаточным питьевым режимом.",
                "Увидимся в назначенное время. Хорошего дня!"
            )
        ),
        Doctor(
            id = "2",
            name = "Dr. Emmly Lestiryno",
            specialtyRo = "Medic Generalist",
            specialtyEn = "General Practitioner",
            specialtyRu = "Общая практика",
            clinicRo = "Centrul Medical Medpark, Chișinău",
            clinicEn = "Medpark Medical Center, Chisinau",
            clinicRu = "Медицинский центр Медпарк, Кишинев",
            priceMdl = 600.0,
            rating = 4.8,
            distance = "500m",
            imageUrl = "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?w=400",
            descriptionRo = "Dr. Emmly Lestiryno oferă consultații generale pentru întreaga familie, diagnostic rapid și planuri personalizate de tratament bazate pe standarde europene.",
            descriptionEn = "Dr. Emmly Lestiryno provides general consultations for the whole family, rapid diagnostics and personalized treatment plans based on European standards.",
            descriptionRu = "Др. Эммли Лестирино предоставляет общие консультации для всей семьи, быструю диагностику и индивидуальные планы лечения на основе европейских стандартов.",
            workingDaysRo = listOf("Luni", "Miercuri", "Vineri"),
            workingDaysEn = listOf("Mon", "Wed", "Fri"),
            workingDaysRu = listOf("Пн", "Ср", "Пт"),
            workingHours = listOf("08:30", "10:00", "13:30", "16:00"),
            phoneNumber = "+373 22 40 58 20",
            isFavorite = true,
            chatResponsesRo = listOf(
                "Salutare! Cu ce problemă de sănătate vă pot ajuta astăzi?",
                "Este important să efectuăm un set complet de analize generale.",
                "Vă aștept la Centrul Medical Medpark la ora programată.",
                "Evitați automedicația până la consultul fizic din cabinet.",
                "Sănătate multă! Ne vedem curând."
            ),
            chatResponsesEn = listOf(
                "Hello! What health issue can I help you with today?",
                "It is important to perform a complete set of general blood tests.",
                "I'll see you at Medpark Medical Center at the scheduled time.",
                "Avoid self-medication until your physical consultation.",
                "Wishing you good health! See you soon."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Какая проблема со здоровьем вас беспокоит?",
                "Важно сдать полный спектр общих анализов крови.",
                "Жду вас в медицинском центре Медпарк в назначенное время.",
                "Избегайте самолечения до очной консультации.",
                "Желаю крепкого здоровья! До скорой встречи."
            )
        ),
        Doctor(
            id = "3",
            name = "Dr. Sonja Littel",
            specialtyRo = "Stomatolog Specialist",
            specialtyEn = "Dental Specialist",
            specialtyRu = "Стоматолог-специалист",
            clinicRo = "Clinica Stomatologică Dentaria, Chișinău",
            clinicEn = "Dentaria Dental Clinic, Chisinau",
            clinicRu = "Стоматологическая клиника Денталия, Кишинев",
            priceMdl = 1200.0,
            rating = 5.0,
            distance = "950m",
            imageUrl = "https://images.unsplash.com/photo-1594824813574-1296c5c02b37?w=400",
            descriptionRo = "Specialist în stomatologie estetică și implantologie. Utilizează tehnologii avansate pentru un zâmbet sănătos și strălucitor.",
            descriptionEn = "Specialist in cosmetic dentistry and implantology. Uses advanced technologies for a healthy and bright smile.",
            descriptionRu = "Специалист в эстетической стоматологии и имплантологии. Использует передовые технологии для здоровой и сияющей улыбки.",
            workingDaysRo = listOf("Marți", "Joi", "Sâmbătă"),
            workingDaysEn = listOf("Tue", "Thu", "Sat"),
            workingDaysRu = listOf("Вт", "Чт", "Сб"),
            workingHours = listOf("09:00", "11:00", "14:00", "17:00"),
            phoneNumber = "+373 22 88 99 00",
            chatResponsesRo = listOf(
                "Bună ziua! Vă doare vreun dinte anume sau doriți un control preventiv?",
                "Pentru albire sau igienizare profesională, vă aștept la clinica Dentaria.",
                "Nu consumați alimente reci sau fierbinți cu 2 ore înainte de procedură.",
                "Programarea dumneavoastră a fost salvată în sistem.",
                "Ne vedem la cabinet pentru un zâmbet perfect!"
            ),
            chatResponsesEn = listOf(
                "Hello! Are you experiencing any specific tooth pain or looking for a check-up?",
                "For whitening or professional cleaning, I welcome you at Dentaria clinic.",
                "Avoid hot or cold foods 2 hours before the procedure.",
                "Your appointment has been saved in our system.",
                "See you at the office for a perfect smile!"
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Вас беспокоит боль в каком-то зубе или нужен осмотр?",
                "Для отбеливания или профгигиены жду вас в клинике Денталия.",
                "Не употребляйте горячую или холодную пищу за 2 часа до процедуры.",
                "Ваша запись сохранена в системе.",
                "Увидимся в кабинете для создания идеальной улыбки!"
            )
        ),
        Doctor(
            id = "4",
            name = "Dr. Upul Denteeth",
            specialtyRo = "Stomatolog Chirurgie",
            specialtyEn = "Dental Surgeon",
            specialtyRu = "Стоматолог-хирург",
            clinicRo = "Spitalul Clinic Republican, Chișinău",
            clinicEn = "Republican Clinical Hospital, Chisinau",
            clinicRu = "Республиканская клиническая больница, Кишинев",
            priceMdl = 1500.0,
            rating = 4.9,
            distance = "1.2km",
            imageUrl = "https://images.unsplash.com/photo-1622253692010-333f2da6031d?w=400",
            descriptionRo = "Dr. Upul este chirurg stomatolog cu peste 12 ani de experiență în intervenții complexe și stomatologie generală avansată în Chișinău.",
            descriptionEn = "Dr. Upul is a dental surgeon with over 12 years of experience in complex interventions and advanced general dentistry in Chisinau.",
            descriptionRu = "Др. Упул — стоматолог-хирург с более чем 12-летним опытом сложных вмешательств и передовой общей стоматологии в Кишиневе.",
            workingDaysRo = listOf("Luni", "Marți", "Vineri"),
            workingDaysEn = listOf("Mon", "Tue", "Fri"),
            workingDaysRu = listOf("Пн", "Вт", "Пт"),
            workingHours = listOf("10:00", "12:00", "15:00"),
            phoneNumber = "+373 22 20 10 30",
            chatResponsesRo = listOf(
                "Salutări! Este vorba despre o extracție sau un implant dentar?",
                "Vă rog să veniți cu o radiografie panoramică recentă.",
                "Intervenția chirurgicală va fi efectuată sub anestezie locală modernă.",
                "Programarea dumneavoastră chirurgicală este confirmată.",
                "Nu ezitați să mă contactați dacă aveți întrebări post-operatorii."
            ),
            chatResponsesEn = listOf(
                "Greetings! Is this about a tooth extraction or a dental implant?",
                "Please bring a recent panoramic X-ray to the consultation.",
                "The surgical procedure will be performed under modern local anesthesia.",
                "Your surgical appointment is confirmed.",
                "Feel free to contact me if you have post-op questions."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Речь идет об удалении зуба или об имплантации?",
                "Пожалуйста, возьмите с собой свежий панорамный снимок.",
                "Хирургическое вмешательство пройдет под современной анестезией.",
                "Ваша хирургическая запись подтверждена.",
                "Обращайтесь, если возникнут вопросы после операции."
            )
        ),
        Doctor(
            id = "5",
            name = "Dr. Ana Munteanu",
            specialtyRo = "Oftalmolog",
            specialtyEn = "Ophthalmologist",
            specialtyRu = "Офтальмолог",
            clinicRo = "Centrul de Diagnostic German, Chișinău",
            clinicEn = "German Diagnostic Center, Chisinau",
            clinicRu = "Немецкий диагностический центр, Кишинев",
            priceMdl = 700.0,
            rating = 4.7,
            distance = "2.1km",
            imageUrl = "https://images.unsplash.com/photo-1594824813574-1296c5c02b37?w=400",
            descriptionRo = "Specialist în diagnosticarea și tratamentul afecțiunilor oculare, corecția vederii cu laser și chirurgia cataractei.",
            descriptionEn = "Specialist in diagnosis and treatment of eye conditions, laser vision correction and cataract surgery.",
            descriptionRu = "Специалист по диагностике и лечению глазных заболеваний, лазерной коррекции зрения и хирургии катаракты.",
            workingDaysRo = listOf("Miercuri", "Joi", "Vineri"),
            workingDaysEn = listOf("Wed", "Thu", "Fri"),
            workingDaysRu = listOf("Ср", "Чт", "Пт"),
            workingHours = listOf("09:00", "11:30", "14:00", "16:30"),
            phoneNumber = "+373 22 84 00 11",
            chatResponsesRo = listOf(
                "Bună ziua! Simțiți oboseală oculară sau scăderea vederii?",
                "La consultație vă vom măsura acuitatea vizuală și tensiunea intraoculară.",
                "Dacă purtați ochelari sau lentile, vă rugăm să îi aduceți cu dumneavoastră.",
                "Programarea la Centrul de Diagnostic German a fost înregistrată.",
                "Protejați-vă ochii de ecrane excesive. O zi bună!"
            ),
            chatResponsesEn = listOf(
                "Hello! Do you experience eye strain or blurred vision?",
                "During consultation we will test your visual acuity and eye pressure.",
                "If you wear glasses or contact lenses, please bring them along.",
                "Your appointment at German Diagnostic Center is registered.",
                "Protect your eyes from excessive screens. Have a great day!"
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Чувствуете усталость глаз или ухудшение зрения?",
                "На консультации мы проверим остроту зрения и внутриглазное давление.",
                "Если вы носите очки или линзы, пожалуйста, возьмите их с собой.",
                "Ваша запись в Немецкий диагностический центр зарегистрирована.",
                "Берегите глаза от избыточных экранов. Хорошего дня!"
            )
        ),
        Doctor(
            id = "6",
            name = "Dr. Ion Ceban",
            specialtyRo = "Cardiolog",
            specialtyEn = "Cardiologist",
            specialtyRu = "Кардиолог",
            clinicRo = "Institutul de Cardiologie, Chișinău",
            clinicEn = "Cardiology Institute, Chisinau",
            clinicRu = "Институт кардиологии, Кишинев",
            priceMdl = 950.0,
            rating = 4.9,
            distance = "1.5km",
            imageUrl = "https://images.unsplash.com/photo-1537368910025-700350fe46c7?w=400",
            descriptionRo = "Cardiolog cu experiență în ecocardiografie, monitorizare ECG și tratamentul bolilor cardiovasculare.",
            descriptionEn = "Cardiologist experienced in echocardiography, ECG monitoring and cardiovascular disease treatment.",
            descriptionRu = "Кардиолог с опытом эхокардиографии, холтеровского мониторирования и лечения сердечно-сосудистых заболеваний.",
            workingDaysRo = listOf("Luni", "Marți", "Miercuri"),
            workingDaysEn = listOf("Mon", "Tue", "Wed"),
            workingDaysRu = listOf("Пн", "Вт", "Ср"),
            workingHours = listOf("08:00", "10:30", "13:00"),
            phoneNumber = "+373 22 25 46 78",
            chatResponsesRo = listOf(
                "Bună ziua! Aveți episoade de palpitații sau dureri în piept?",
                "Vă recomandăm efectuarea unei electrocardiograme (ECG) înainte de consultație.",
                "Programarea la Institutul de Cardiologie a fost salvată.",
                "Controlul tensiunii arteriale zilnice este esențial pentru inimă.",
                "Vă aștept cu drag la cabinet."
            ),
            chatResponsesEn = listOf(
                "Hello! Do you experience episodes of palpitations or chest pain?",
                "We recommend performing an electrocardiogram (ECG) prior to consultation.",
                "Your appointment at Cardiology Institute has been saved.",
                "Daily blood pressure monitoring is essential for your heart.",
                "I look forward to seeing you at the office."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Бывают ли у вас эпизоды сердцебиения или боли в груди?",
                "Рекомендуем сделать электрокардиограмму (ЭКГ) перед консультацией.",
                "Ваша запись в Институт кардиологии сохранена.",
                "Ежедневный контроль артериального давления важен для сердца.",
                "Жду вас на приеме."
            )
        ),
        Doctor(
            id = "7",
            name = "Dr. Elena Rusu",
            specialtyRo = "Neurolog",
            specialtyEn = "Neurologist",
            specialtyRu = "Невролог",
            clinicRo = "Spitalul Clinic Municipal, Chișinău",
            clinicEn = "Municipal Clinical Hospital, Chisinau",
            clinicRu = "Муниципальная клиническая больница, Кишинев",
            priceMdl = 850.0,
            rating = 4.8,
            distance = "2.4km",
            imageUrl = "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?w=400",
            descriptionRo = "Specialist în tulburări ale sistemului nervos, migrene, dureri de spate și afecțiuni neurovasculare.",
            descriptionEn = "Specialist in nervous system disorders, migraines, back pain and neurovascular conditions.",
            descriptionRu = "Специалист по расстройствам нервной системы, мигреням, болям в спине и нейрососудистым заболеваниям.",
            workingDaysRo = listOf("Marți", "Joi", "Vineri"),
            workingDaysEn = listOf("Tue", "Thu", "Fri"),
            workingDaysRu = listOf("Вт", "Чт", "Пт"),
            workingHours = listOf("09:30", "12:00", "14:30"),
            phoneNumber = "+373 22 33 44 55",
            chatResponsesRo = listOf(
                "Salutări! Vă confruntați cu dureri de cap persistente sau amețeli?",
                "Odihna corespunzătoare este primul pas în recuperarea sistemului nervos.",
                "Programarea dumneavoastră neurologică a fost înregistrată.",
                "Notați frecvența crizelor de migrenă pentru a le analiza împreună.",
                "Ne vedem la Spitalul Clinic Municipal."
            ),
            chatResponsesEn = listOf(
                "Greetings! Are you experiencing persistent headaches or dizziness?",
                "Proper rest is the first step in nervous system recovery.",
                "Your neurological appointment has been registered.",
                "Keep track of migraine frequency so we can analyze them together.",
                "See you at the Municipal Clinical Hospital."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Беспокоят ли вас частые головные боли или головокружение?",
                "Полноценный отдых — первый шаг к восстановлению нервной системы.",
                "Ваша неврологическая запись зарегистрирована.",
                "Записывайте частоту приступов мигрени для совместного анализа.",
                "Увидимся в Муниципальной клинической больнице."
            )
        ),
        Doctor(
            id = "8",
            name = "Dr. Vasile Bivol",
            specialtyRo = "ORL Specialist",
            specialtyEn = "ENT Specialist",
            specialtyRu = "ЛОР-специалист",
            clinicRo = "Centrul Medical Extramed, Chișinău",
            clinicEn = "Extramed Medical Center, Chisinau",
            clinicRu = "Медицинский центр Экстрамед, Кишинев",
            priceMdl = 650.0,
            rating = 4.6,
            distance = "1.8km",
            imageUrl = "https://images.unsplash.com/photo-1622253692010-333f2da6031d?w=400",
            descriptionRo = "Diagnostic și tratament modern pentru afecțiuni ale urechii, nasului și gâtului la adulți și copii.",
            descriptionEn = "Modern diagnosis and treatment for ear, nose and throat conditions in adults and children.",
            descriptionRu = "Современная диагностика и лечение заболеваний уха, горла и носа у взрослых и детей.",
            workingDaysRo = listOf("Luni", "Miercuri", "Sâmbătă"),
            workingDaysEn = listOf("Mon", "Wed", "Sat"),
            workingDaysRu = listOf("Пн", "Ср", "Сб"),
            workingHours = listOf("09:00", "11:00", "15:30"),
            phoneNumber = "+373 22 77 88 99",
            chatResponsesRo = listOf(
                "Bună ziua! Aveți congestie nazală sau dureri în gât?",
                "Vă aștept la Centrul Medical Extramed pentru un consult ORL complet.",
                "Evitați picăturile nazale vasoconstrictoare în exces.",
                "Programarea dumneavoastră a fost salvată cu succes.",
                "Sănătate și respirație ușoară!"
            ),
            chatResponsesEn = listOf(
                "Hello! Do you have nasal congestion or sore throat?",
                "I welcome you at Extramed Medical Center for a complete ENT check.",
                "Avoid excessive use of decongestant nasal drops.",
                "Your appointment has been successfully saved.",
                "Wishing you good health and clear breathing!"
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Есть ли у вас заложенность носа или боль в горле?",
                "Жду вас в медицинском центре Экстрамед для полного ЛОР-осмотра.",
                "Избегайте чрезмерного применения сосудосуживающих капель.",
                "Ваша запись успешно сохранена.",
                "Здоровья и легкого дыхания!"
            )
        ),
        Doctor(
            id = "9",
            name = "Dr. Natalia Cheptene",
            specialtyRo = "Dermatolog",
            specialtyEn = "Dermatologist",
            specialtyRu = "Дерматолог",
            clinicRo = "Clinica DermaPrime, Chișinău",
            clinicEn = "DermaPrime Clinic, Chisinau",
            clinicRu = "Клиника ДермаПрайм, Кишинев",
            priceMdl = 750.0,
            rating = 4.9,
            distance = "800m",
            imageUrl = "https://images.unsplash.com/photo-1594824813574-1296c5c02b37?w=400",
            descriptionRo = "Dermatologie estetică și medicală, tratamentul dermatozelor, acneei și videodermatoscopia alunițelor.",
            descriptionEn = "Esthetic and medical dermatology, treatment of skin conditions, acne and mole videodermatoscopy.",
            descriptionRu = "Эстетическая и медицинская дерматология, лечение кожных заболеваний, акне и видеодерматоскопия родинок.",
            workingDaysRo = listOf("Marți", "Joi", "Vineri"),
            workingDaysEn = listOf("Tue", "Thu", "Fri"),
            workingDaysRu = listOf("Вт", "Чт", "Пт"),
            workingHours = listOf("10:00", "13:00", "16:00"),
            phoneNumber = "+373 22 11 22 33",
            chatResponsesRo = listOf(
                "Salutări! Ce problemă dermatologică vă deranjează?",
                "Nu aplicați creme necunoscute pe erupții înainte de diagnostic.",
                "Programarea la Clinica DermaPrime a fost confirmată.",
                "Protecția solară zilnică este esențială pentru sănătatea pielii.",
                "Vă aștept la cabinet."
            ),
            chatResponsesEn = listOf(
                "Greetings! What skin issue is bothering you?",
                "Do not apply unknown creams on rashes before consultation.",
                "Your appointment at DermaPrime Clinic is confirmed.",
                "Daily sunscreen is essential for healthy skin.",
                "I look forward to your visit."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Какая дерматологическая проблема вас беспокоит?",
                "Не наносите незнакомые кремы на высыпания до консультации.",
                "Ваша запись в клинику ДермаПрайм подтверждена.",
                "Ежедневная защита от солнца важна для здоровья кожи.",
                "Жду вас на приеме."
            )
        ),
        Doctor(
            id = "10",
            name = "Dr. Oleg Gurău",
            specialtyRo = "Ortoped",
            specialtyEn = "Orthopedist",
            specialtyRu = "Ортопед",
            clinicRo = "Spitalul Sfânta Treime, Chișinău",
            clinicEn = "Holy Trinity Hospital, Chisinau",
            clinicRu = "Больница Святой Троицы, Кишинев",
            priceMdl = 1100.0,
            rating = 4.8,
            distance = "3.0km",
            imageUrl = "https://images.unsplash.com/photo-1537368910025-700350fe46c7?w=400",
            descriptionRo = "Specialist în traumatisme, chirurgia aparatului locomotor și recuperare medicală avansată.",
            descriptionEn = "Specialist in traumatology, musculoskeletal surgery and advanced medical recovery.",
            descriptionRu = "Специалист по травматологии, хирургии опорно-двигательного аппарата и расширенному восстановлению.",
            workingDaysRo = listOf("Luni", "Marți", "Joi"),
            workingDaysEn = listOf("Mon", "Tue", "Thu"),
            workingDaysRu = listOf("Пн", "Вт", "Чт"),
            workingHours = listOf("08:30", "11:00", "14:00"),
            phoneNumber = "+373 22 99 11 22",
            chatResponsesRo = listOf(
                "Bună ziua! Aveți dureri articulare sau ați suferit un traumatism?",
                "Radiografia sau RMN-ul zonei afectate ne va ajuta enorm.",
                "Programarea la Spitalul Sfânta Treime a fost înregistrată.",
                "Evitați efortul fizic intens până la consult.",
                "Ne vedem la data stabilită."
            ),
            chatResponsesEn = listOf(
                "Hello! Do you have joint pain or suffered a trauma?",
                "An X-ray or MRI of the affected area will help us immensely.",
                "Your appointment at Holy Trinity Hospital is registered.",
                "Avoid strenuous physical effort until consultation.",
                "See you on the scheduled date."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Есть ли боли в суставах или была травма?",
                "Рентген или МРТ поврежденной зоны очень поможет в диагностике.",
                "Ваша запись в больницу Святой Троицы зарегистрирована.",
                "Избегайте тяжелых физических нагрузок до приема.",
                "Увидимся в назначенную дату."
            )
        ),
        Doctor(
            id = "11",
            name = "Dr. Cristina Botnari",
            specialtyRo = "Endocrinolog",
            specialtyEn = "Endocrinologist",
            specialtyRu = "Эндокринолог",
            clinicRo = "Centrul Medical Sante, Chișinău",
            clinicEn = "Sante Medical Center, Chisinau",
            clinicRu = "Медицинский центр Санте, Кишинев",
            priceMdl = 700.0,
            rating = 4.7,
            distance = "1.1km",
            imageUrl = "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?w=400",
            descriptionRo = "Diagnostic și tratament pentru afecțiuni tiroidiene, diabet zahar și tulburări hormonale.",
            descriptionEn = "Diagnosis and treatment for thyroid conditions, diabetes and hormonal disorders.",
            descriptionRu = "Диагностика и лечение заболеваний щитовидной железы, сахарного диабета и гормональных нарушений.",
            workingDaysRo = listOf("Miercuri", "Vineri", "Sâmbătă"),
            workingDaysEn = listOf("Wed", "Fri", "Sat"),
            workingDaysRu = listOf("Ср", "Пт", "Сб"),
            workingHours = listOf("09:00", "12:00", "15:00"),
            phoneNumber = "+373 22 44 55 66",
            chatResponsesRo = listOf(
                "Bună ziua! Ați efectuat recent analize pentru hormoni tiroidieni?",
                "Pentru controlul glicemiei, este bine să veniți pe nemâncate.",
                "Programarea la Centrul Medical Sante a fost salvată.",
                "Echilibrul hormonal este cheia energiei zilnice.",
                "Vă aștept la consultație."
            ),
            chatResponsesEn = listOf(
                "Hello! Have you recently done thyroid hormone tests?",
                "For blood sugar control, it's best to come fasting.",
                "Your appointment at Sante Medical Center has been saved.",
                "Hormonal balance is the key to daily energy.",
                "I look forward to your consultation."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Сдавали ли вы недавно анализы на гормоны щитовидной железы?",
                "Для контроля сахара в крови лучше приходить натощак.",
                "Ваша запись в медицинский центр Санте сохранена.",
                "Гормональный баланс — залог ежедневной энергии.",
                "Жду вас на консультацию."
            )
        ),
        Doctor(
            id = "12",
            name = "Dr. Mihai Gane",
            specialtyRo = "Gastroenterolog",
            specialtyEn = "Gastroenterologist",
            specialtyRu = "Гастроэнтеролог",
            clinicRo = "Clinica GastroMed, Chișinău",
            clinicEn = "GastroMed Clinic, Chisinau",
            clinicRu = "Клиника ГастроМед, Кишинев",
            priceMdl = 850.0,
            rating = 4.9,
            distance = "1.9km",
            imageUrl = "https://images.unsplash.com/photo-1622253692010-333f2da6031d?w=400",
            descriptionRo = "Consultații și investigații endoscopice avansate pentru boli digestive și hepatice.",
            descriptionEn = "Consultations and advanced endoscopic investigations for digestive and liver diseases.",
            descriptionRu = "Консультации и расширенные эндоскопические исследования заболеваний органов пищеварения и печени.",
            workingDaysRo = listOf("Luni", "Marți", "Joi"),
            workingDaysEn = listOf("Mon", "Tue", "Thu"),
            workingDaysRu = listOf("Пн", "Вт", "Чт"),
            workingHours = listOf("08:00", "10:30", "13:30"),
            phoneNumber = "+373 22 66 77 88",
            chatResponsesRo = listOf(
                "Salutări! Aveți arsuri la stomac sau tulburări digestive?",
                "Regimul alimentar ușor este recomandat înaintea consultului.",
                "Programarea la GastroMed a fost înregistrată.",
                "Sănătatea digestivă influențează starea întregului organism.",
                "Ne vedem la clinică."
            ),
            chatResponsesEn = listOf(
                "Greetings! Are you experiencing heartburn or digestive issues?",
                "A light diet is recommended prior to consultation.",
                "Your appointment at GastroMed has been registered.",
                "Digestive health affects the whole body.",
                "See you at the clinic."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Беспокоят ли вас изжога или проблемы с пищеварением?",
                "Перед консультацией рекомендуется легкая диета.",
                "Ваша запись в ГастроМед зарегистрирована.",
                "Здоровье пищеварения влияет на весь организм.",
                "Увидимся в клинике."
            )
        ),
        Doctor(
            id = "13",
            name = "Dr. Svetlana Tofan",
            specialtyRo = "Pediatru",
            specialtyEn = "Pediatrician",
            specialtyRu = "Педиатр",
            clinicRo = "Centrul NeoMed, Chișinău",
            clinicEn = "NeoMed Center, Chisinau",
            clinicRu = "Центр НеоМед, Кишинев",
            priceMdl = 650.0,
            rating = 4.8,
            distance = "1.4km",
            imageUrl = "https://images.unsplash.com/photo-1594824813574-1296c5c02b37?w=400",
            descriptionRo = "Îngrijire medicală dedicată nou-născuților, monitorizarea creșterii și vaccinare conform programului național.",
            descriptionEn = "Dedicated medical care for newborns, growth monitoring and vaccination according to national schedule.",
            descriptionRu = "Специализированная медицинская помощь новорожденным, мониторинг роста и вакцинация.",
            workingDaysRo = listOf("Luni", "Miercuri", "Vineri"),
            workingDaysEn = listOf("Mon", "Wed", "Fri"),
            workingDaysRu = listOf("Пн", "Ср", "Пт"),
            workingHours = listOf("09:00", "11:00", "14:00"),
            phoneNumber = "+373 22 33 22 11",
            chatResponsesRo = listOf(
                "Bună ziua! Cum se simte bebelușul astăzi?",
                "Verificați programul de vaccinare înainte de vizită.",
                "Programarea la Centrul NeoMed a fost salvată.",
                "Alimentația sănătoasă a mamei și a copilului este prioritară.",
                "Vă așteptăm cu drag!"
            ),
            chatResponsesEn = listOf(
                "Hello! How is the baby feeling today?",
                "Check the vaccination schedule before your visit.",
                "Your appointment at NeoMed Center has been saved.",
                "Healthy nutrition for mother and child is a priority.",
                "We look forward to seeing you!"
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Как себя чувствует малыш сегодня?",
                "Проверьте график вакцинации перед визитом.",
                "Ваша запись в центр НеоМед сохранена.",
                "Здоровое питание мамы и ребенка — главный приоритет.",
                "Ждем вас!"
            )
        ),
        Doctor(
            id = "14",
            name = "Dr. Dorin Popa",
            specialtyRo = "Urolog",
            specialtyEn = "Urologist",
            specialtyRu = "Уролог",
            clinicRo = "Spitalul Clinica Sante, Chișinău",
            clinicEn = "Sante Clinic Hospital, Chisinau",
            clinicRu = "Больница Клиника Санте, Кишинев",
            priceMdl = 900.0,
            rating = 4.7,
            distance = "2.2km",
            imageUrl = "https://images.unsplash.com/photo-1537368910025-700350fe46c7?w=400",
            descriptionRo = "Tratamentul modern al afecțiunilor Renale, vezicii urinare și prostatei cu echipamente de ultimă generație.",
            descriptionEn = "Modern treatment of kidney, bladder and prostate conditions with state-of-the-art equipment.",
            descriptionRu = "Современное лечение заболеваний почек, мочевого пузыря и предстательной железы на новейшем оборудовании.",
            workingDaysRo = listOf("Marți", "Joi", "Sâmbătă"),
            workingDaysEn = listOf("Tue", "Thu", "Sat"),
            workingDaysRu = listOf("Вт", "Чт", "Сб"),
            workingHours = listOf("10:00", "13:00", "16:30"),
            phoneNumber = "+373 22 55 66 77",
            chatResponsesRo = listOf(
                "Salutări! Aveți disconfort sau simptome urinare?",
                "O ecografie renală recentă ne va fi de mare ajutor.",
                "Programarea la Clinica Sante a fost înregistrată.",
                "Hidratarea corectă este extrem de importantă.",
                "Ne vedem la cabinet."
            ),
            chatResponsesEn = listOf(
                "Greetings! Are you experiencing discomfort or urinary symptoms?",
                "A recent kidney ultrasound will be very helpful.",
                "Your appointment at Sante Clinic has been registered.",
                "Proper hydration is extremely important.",
                "See you at the office."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Есть ли дискомфорт или симптомы со стороны мочевыводящих путей?",
                "Свежее УЗИ почек очень поможет на приеме.",
                "Ваша запись в клинику Санте зарегистрирована.",
                "Правильная гидратация крайне важна.",
                "Увидимся в кабинете."
            )
        ),
        Doctor(
            id = "15",
            name = "Dr. Irina Ursu",
            specialtyRo = "Psihiatru / Psihoterapeut",
            specialtyEn = "Psychiatrist / Psychotherapist",
            specialtyRu = "Психиатр / Психотерапевт",
            clinicRo = "Centrul de Sănătate Mentală, Chișinău",
            clinicEn = "Mental Health Center, Chisinau",
            clinicRu = "Центр психического здоровья, Кишинев",
            priceMdl = 800.0,
            rating = 4.9,
            distance = "1.7km",
            imageUrl = "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?w=400",
            descriptionRo = "Consiliere psihologică, managementul stresului, anxietății și depresiei într-un mediu confidențial și empatic.",
            descriptionEn = "Psychological counseling, stress, anxiety and depression management in a confidential and empathetic environment.",
            descriptionRu = "Психологическое консультирование, управление стрессом, тревогой и депрессией в конфиденциальной обстановке.",
            workingDaysRo = listOf("Luni", "Miercuri", "Vineri"),
            workingDaysEn = listOf("Mon", "Wed", "Fri"),
            workingDaysRu = listOf("Пн", "Ср", "Пт"),
            workingHours = listOf("11:00", "13:30", "16:00"),
            phoneNumber = "+373 22 99 88 77",
            chatResponsesRo = listOf(
                "Bună ziua! Sunt aici să vă ascult și să vă ofer un spațiu sigur și confidențial.",
                "Stresul cotidian poate fi gestionat prin tehnici corecte de relaxare.",
                "Programarea la Centrul de Sănătate Mentală a fost confirmată.",
                "Aveți grijă de starea voastră emoțională. Sunteți pe primul loc.",
                "Vă aștept la ședința de consiliere."
            ),
            chatResponsesEn = listOf(
                "Hello! I am here to listen and provide a safe, confidential space.",
                "Daily stress can be managed through proper relaxation techniques.",
                "Your appointment at Mental Health Center is confirmed.",
                "Take care of your emotional well-being. You come first.",
                "I look forward to our counseling session."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Я здесь, чтобы выслушать и предоставить безопасное пространство.",
                "Ежедневный стресс можно преодолеть с помощью техник релаксации.",
                "Ваша запись в Центр психического здоровья подтверждена.",
                "Заботьтесь о своем эмоциональном состоянии. Вы на первом месте.",
                "Жду вас на сеансе консультирования."
            )
        ),
        Doctor(
            id = "16",
            name = "Dr. Radu Cazacu",
            specialtyRo = "Cardiolog Principal",
            specialtyEn = "Senior Cardiologist",
            specialtyRu = "Старший кардиолог",
            clinicRo = "Centrul Medical Medpark, Chișinău",
            clinicEn = "Medpark Medical Center, Chisinau",
            clinicRu = "Медицинский центр Медпарк, Кишинев",
            priceMdl = 1200.0,
            rating = 5.0,
            distance = "1.1km",
            imageUrl = "https://images.unsplash.com/photo-1622253692010-333f2da6031d?w=400",
            descriptionRo = "Expert în cardiologie intervențională și chirurgie cardiovasculară minim invazivă.",
            descriptionEn = "Expert in interventional cardiology and minimally invasive cardiovascular surgery.",
            descriptionRu = "Эксперт в интервенционной кардиологии и малоинвазивной сердечно-сосудистой хирургии.",
            workingDaysRo = listOf("Marți", "Joi", "Sâmbătă"),
            workingDaysEn = listOf("Tue", "Thu", "Sat"),
            workingDaysRu = listOf("Вт", "Чт", "Сб"),
            workingHours = listOf("09:00", "11:30", "15:00"),
            phoneNumber = "+373 22 40 50 60",
            chatResponsesRo = listOf(
                "Salutări! Expertiza mea este în cardiologie intervențională.",
                "Vă rog să aduceți toate investigațiile cardiologice anterioare.",
                "Programarea la Medpark a fost înregistrată.",
                "Mențineți un stil de viață activ și fără fumat.",
                "Ne vedem la clinică."
            ),
            chatResponsesEn = listOf(
                "Greetings! My expertise is in interventional cardiology.",
                "Please bring all previous cardiology investigations.",
                "Your appointment at Medpark has been registered.",
                "Maintain an active, smoke-free lifestyle.",
                "See you at the clinic."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Моя специализация — интервенционная кардиология.",
                "Пожалуйста, принесите все предыдущие кардиологические исследования.",
                "Ваша запись в Медпарк зарегистрирована.",
                "Ведите активный образ жизни без курения.",
                "Увидимся в клинике."
            )
        ),
        Doctor(
            id = "17",
            name = "Dr. Mariana Ciorbă",
            specialtyRo = "Stomatolog Ortodont",
            specialtyEn = "Orthodontist",
            specialtyRu = "Ортодонт",
            clinicRo = "Clinica Stomatologică Omnident, Chișinău",
            clinicEn = "Omnident Dental Clinic, Chisinau",
            clinicRu = "Стоматологическая клиника Омнидент, Кишинев",
            priceMdl = 1000.0,
            rating = 4.9,
            distance = "850m",
            imageUrl = "https://images.unsplash.com/photo-1594824813574-1296c5c02b37?w=400",
            descriptionRo = "Corectarea poziției dinților și a ocluziei la copii și adulți folosind aparate dentare moderne.",
            descriptionEn = "Correction of teeth alignment and occlusion in children and adults using modern braces.",
            descriptionRu = "Исправление прикуса и положения зубов у детей и взрослых с помощью современных брекет-систем.",
            workingDaysRo = listOf("Luni", "Miercuri", "Vineri"),
            workingDaysEn = listOf("Mon", "Wed", "Fri"),
            workingDaysRu = listOf("Пн", "Ср", "Пт"),
            workingHours = listOf("10:00", "12:30", "15:30"),
            phoneNumber = "+373 22 77 66 55",
            chatResponsesRo = listOf(
                "Bună ziua! Doriți un aparat dentar metalic sau safir?",
                "Consultația ortodontică include analiza modelelor de studiu.",
                "Programarea la Omnident a fost salvată.",
                "Igienizarea dentară este vitală când purtați aparat ortodontic.",
                "Ne vedem pentru zâmbete drepte!"
            ),
            chatResponsesEn = listOf(
                "Hello! Are you interested in metal or sapphire braces?",
                "Orthodontic consultation includes study model analysis.",
                "Your appointment at Omnident has been saved.",
                "Dental hygiene is vital when wearing braces.",
                "See you for straight smiles!"
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Вас интересуют металлические или сапфировые брекеты?",
                "Ортодонтическая консультация включает анализ моделей.",
                "Ваша запись в Омнидент сохранена.",
                "Гигиена зубов жизненно важна при ношении брекетов.",
                "Увидимся для создания ровной улыбки!"
            )
        ),
        Doctor(
            id = "18",
            name = "Dr. Victor Cojocaru",
            specialtyRo = "Pediatru Generalist",
            specialtyEn = "General Pediatrician",
            specialtyRu = "Врач-педиатр",
            clinicRo = "Spitalul Clinic Municipal de Copii, Chișinău",
            clinicEn = "Municipal Children's Hospital, Chisinau",
            clinicRu = "Муниципальная детская больница, Кишинев",
            priceMdl = 600.0,
            rating = 4.8,
            distance = "1.6km",
            imageUrl = "https://images.unsplash.com/photo-1537368910025-700350fe46c7?w=400",
            descriptionRo = "Consult de specialitate pentru afecțiuni pediatrice acute și cronice, imunizare și sfaturi nutriționale.",
            descriptionEn = "Specialized consultation for acute and chronic pediatric conditions, immunization and nutritional advice.",
            descriptionRu = "Специализированная консультация по острым и хроническим детским заболеваниям, иммунизация.",
            workingDaysRo = listOf("Marți", "Joi", "Sâmbătă"),
            workingDaysEn = listOf("Tue", "Thu", "Sat"),
            workingDaysRu = listOf("Вт", "Чт", "Сб"),
            workingHours = listOf("09:00", "11:00", "14:00"),
            phoneNumber = "+373 22 12 34 56",
            chatResponsesRo = listOf(
                "Salutări! Ce simptome prezintă copilul?",
                "Urmăriți temperatura și asigurați o bună hidratare.",
                "Programarea la Spitalul Clinic Municipal de Copii a fost confirmată.",
                "Alimentația bogată în vitamine ajută imunitatea celor mici.",
                "Vă așteptăm la consult."
            ),
            chatResponsesEn = listOf(
                "Greetings! What symptoms does the child have?",
                "Monitor temperature and ensure good hydration.",
                "Your appointment at Municipal Children's Hospital is confirmed.",
                "Vitamin-rich nutrition helps children's immunity.",
                "We look forward to your consultation."
            ),
            chatResponsesRu = listOf(
                "Здравствуйте! Какие симптомы у ребенка?",
                "Следите за температурой и обеспечьте хорошее питье.",
                "Ваша запись в Муниципальную детскую больницу подтверждена.",
                "Витаминное питание помогает иммунитету детей.",
                "Ждем вас на приеме."
            )
        )
    )

    val bookedAppointments = mutableStateListOf<BookedAppointment>()
    val activeChats = mutableStateListOf<ChatThread>()
}
