package com.mine.quiz.config;

import com.mine.quiz.model.Article;
import com.mine.quiz.repository.ArticleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    
    private final ArticleRepository articleRepository;
    
    public DataInitializer(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    
    @Override
    public void run(String... args) {
        logger.info("Initializing database with MINE articles...");
        
        // Article 1: The Resource Curse
        Article article1 = new Article();
        article1.setTitle("The Resource Curse: The Paradox of Weakness in Oil-Rich Countries");
        article1.setAuthor("Muslim Intellectual Network");
        article1.setPublishedAt(LocalDateTime.of(2024, 11, 30, 10, 0));
        article1.setReadingTimeMinutes(8);
        article1.setExcerpt("The Middle East has been a theater for foreign powers to play out their oil-driven interests, leading to devastating consequences for the region and its people.");
        article1.setContent("""
            The oil revenue of Saudi Arabia in 1975 was approximately $25 billion (equivalent to $150 billion in 2024 dollars). Despite its immense resource wealth, Saudi Arabia has not established itself among the world's top ten superpowers. Saudi Arabia is not an exception; resource-rich countries like Venezuela, Libya, and Nigeria are in even worse situations.
            
            The Resource Curse, also known as the paradox of plenty, is the counterintuitive phenomenon where countries rich in oil and natural resources often experience slower economic growth, weak development outcomes, and greater political instability compared to resource-poor nations. While natural resource wealth is an economic boon, its mismanagement or adverse side effects can hinder a nation's long-term development.
            
            CAUSES OF THE RESOURCE CURSE:
            
            1. Conflict and Political Instability
            Natural resources often become a source of conflict, especially in countries with weak governance. Competition over resource ownership will lead to both invited and uninvited foreign interference. Classic examples include uninvited French intervention in African countries and invited US intervention in the Middle East. Familial, political, or ethnic groups may forge alliances to secure resources for themselves. Competition over resource wealth can fuel corruption, civil wars, or regional tensions.
            
            2. Dutch Disease
            The term "Dutch disease" originated from the Netherlands in the 1960s after the discovery of natural gas in the North Sea. The sudden inflow of resource revenues strengthens the currency of the country which makes non-resource exports, such as manufacturing, less competitive on global markets. Currency appreciation makes non-resource exports more expensive for foreign buyers, leading to a decline in industries such as manufacturing or agriculture. A booming resource sector can draw labor and capital away from other sectors, driving up costs and reducing their productivity.
            
            3. Revenue Volatility
            Natural resource prices are often highly volatile and dependent on global markets. Countries heavily reliant on resource revenues face economic instability when prices fluctuate. This leads to unstable government budgets and boom-bust cycles.
            
            4. Overdependence on Resources
            Heavy reliance on resource sectors leaves countries vulnerable to global market fluctuations and limits economic diversification. Resource-rich nations may fail to develop robust manufacturing or service sectors.
            
            5. Weak Institutions and Rent-Seeking
            Resource wealth can exacerbate corruption and weaken political institutions. Rent-seeking behavior occurs when elites or interest groups compete to control resource revenues rather than invest them productively.
            
            EXAMPLES:
            - Nigeria: Despite vast oil wealth, Nigeria has struggled with corruption, poor infrastructure, and underdevelopment.
            - Venezuela: Overdependence on oil revenues left Venezuela vulnerable to price drops, leading to economic collapse.
            - DR Congo: Rich in minerals, yet experiencing prolonged conflict and underdevelopment.
            
            HOW TO AVOID THE RESOURCE CURSE:
            Some countries like Norway and Botswana have successfully avoided it by:
            1. Economic Diversification
            2. Stabilization Funds (sovereign wealth funds)
            3. Strong Institutions with transparent governance
            4. Investment in Human Capital
            
            The resource curse is not inevitable, but it stems from specific economic, political, and social dynamics. While natural resources have the potential to drive development, their benefits depend on effective management.
            """);
        
        // Article 2: The Return of the Polymath
        Article article2 = new Article();
        article2.setTitle("The Return of the Polymath: Why Broad Knowledge Matters Today");
        article2.setAuthor("Muslim Intellectual Network");
        article2.setPublishedAt(LocalDateTime.of(2024, 11, 1, 10, 0));
        article2.setReadingTimeMinutes(10);
        article2.setExcerpt("Knowledge is a natural quality of the human mind. When a person is cut off from the knowledge of many things, his world becomes small.");
        article2.setContent("""
            "Knowledge is a natural quality of the human mind. When a person is cut off from the knowledge of many things, his world becomes small." - Ibn Khaldun, Muqaddimah
            
            Today, the academic world is defined by specialization. Education encourages narrowing rather than expanding. Yet as roles evolve and the challenges of the modern world become more complex, interconnected, and multidimensional, they can no longer be understood from a single angle. This is bringing the idea of a polymath mindset back from nostalgia to a practical necessity of the 21st century.
            
            WHAT IS A POLYMATH?
            A polymath is not simply someone who knows many facts. A polymath is a person who can connect knowledge across disciplines to form deeper understanding and better judgment. As contemporary Islamic scholar Dr. Sherman Jackson emphasizes, "We need Muslims who can move between the Islamic tradition and the contemporary world with fluency."
            
            Nassim Taleb argues that over-specialization makes societies fragile because experts often lack awareness of the wider systems in which their expertise operates. Edgar Morin calls for a reform of thinking, arguing that modern knowledge has been "broken into isolated fragments" and that we must "re-connect what has been separated." David Epstein's book Range shows that generalists often outperform specialists in innovation, problem solving, and leadership.
            
            WHY THE MODERN WORLD NEEDS POLYMATHS:
            The modern world is a complex ecosystem shaped by technology, finance, media, geopolitics, psychology, ideology, and cultural narratives. No single field can explain how societies function or why power is distributed the way it is.
            
            For example:
            - Economy cannot be understood without knowledge of politics, society, and behavioral science
            - Technology cannot be understood without Economics and Ethics
            - Politics cannot be understood without Sociology or History
            - International relations shares deep interdependence with History and Economics
            
            THE MUSLIM CONTEXT:
            Many bright, committed Muslims direct their intellectual energy into two areas:
            1. Religious knowledge and normative practice
            2. Narrow domain of vocational expertise
            
            While both are important, they are not enough to navigate and influence the world we live in. When Muslim thought remains confined within its own internal conversations, it becomes reactive rather than strategic. Faith grows, but practical competence remains limited.
            
            CULTIVATING A POLYMATH MINDSET:
            1. Start with reading across disciplines
            2. Engage with diverse perspectives
            3. Connect dots between different fields
            4. Apply knowledge practically
            5. Stay intellectually curious
            
            The return of the polymath is not about becoming an expert in everything, but about developing the ability to think across boundaries, connect disparate ideas, and understand the world in its full complexity.
            """);
        
        // Article 3: Nonlinearity
        Article article3 = new Article();
        article3.setTitle("A Simple Explanation of Nonlinearity: The Root Cause of Complexity in the World");
        article3.setAuthor("Muslim Intellectual Network");
        article3.setPublishedAt(LocalDateTime.of(2025, 1, 30, 10, 0));
        article3.setReadingTimeMinutes(12);
        article3.setExcerpt("Systems are all around us. Understanding their nonlinear behavior is key to solving complex problems.");
        article3.setContent("""
            Systems are all around us, from the simplest mechanisms to the most complex organizations such as the global political and economic order involving millions of actors. The motivation behind our posts on Systems Thinking is that we often look at systemic problems like empowerment, poverty, and inequality and assume that an intuitive solution is possible. However, implementing that simplistic solution can lead to unintended consequences.
            
            Mao Zedong learned this the hard way. In his attempt to create equality in Chinese society, he organized farm collectives where everyone was paid equally, regardless of their effort. As a result, farmers became less motivated to work, leading to a sharp decline in agricultural production and widespread famine.
            
            WHAT IS A SYSTEM?
            A System is not just a random collection of things, but a set of interconnected elements organized to achieve a specific function or purpose. These elements can be people, cells, molecules, or ideas. The interconnections are the relationships between these elements. The purpose of a system is its function or goal.
            
            Understanding a System requires looking beyond individual parts and seeing how they work together to create a pattern of behavior over time.
            
            FEEDBACK LOOPS:
            Feedback loops are important concepts in understanding systems behavior. There are two primary types:
            
            1. Balancing Feedback Loops: Act to stabilize the system's essential property (Stock), like a thermostat maintaining room temperature.
            
            2. Reinforcing Feedback Loops: Self-enhancing loops that lead to exponential growth or decline over time.
            
            NONLINEARITY:
            Nonlinearity means that the relationship between cause and effect is not proportional or straightforward. A small change can produce a large effect, or a large effort might produce minimal results. This is why systems behavior is often surprising and counterintuitive.
            
            Examples of nonlinearity:
            - A slight increase in temperature doesn't linearly increase ice melting; at the freezing point, behavior changes dramatically
            - Doubling marketing spend doesn't double sales
            - Small policy changes can trigger massive social shifts
            
            SHIFTING DOMINANCE:
            Another way nonlinearities surprise us is through shifting dominance, where the relative strengths of feedback loops change. One loop dominates behavior at first, before yielding to another loop.
            
            Example: During a housing crisis, falling home prices create a downward spiral. But government interventions (relief programs, interest rate cuts) can shift dominance from the downward trend to a renewed uptrend in home prices.
            
            This shifting dominance between feedback loops creates complex and dynamic patterns in systems behavior.
            
            IMPLICATIONS:
            Understanding nonlinearity helps us:
            - Avoid simplistic solutions to complex problems
            - Recognize delayed effects of our actions
            - Identify leverage points in systems
            - Anticipate unintended consequences
            - Design more effective interventions
            """);
        
        // Article 4: Al-Khwarizmi
        Article article4 = new Article();
        article4.setTitle("Al-Khwarizmi: A Legacy of Knowledge, Innovation, and Inspiration for Today's Muslim Community");
        article4.setAuthor("Muslim Intellectual Network");
        article4.setPublishedAt(LocalDateTime.of(2024, 11, 3, 10, 0));
        article4.setReadingTimeMinutes(9);
        article4.setExcerpt("Reason and faith are two lights which Allah has given to humanity. With one, we understand the laws of nature; with the other, we understand the purpose of existence.");
        article4.setContent("""
            "Reason and faith are two lights which Allah has given to humanity. With one, we understand the laws of nature; with the other, we understand the purpose of existence." - Muhammad Abduh
            
            Imagine a 10-year-old learning to compute the unknown x in a simple linear equation. Long ago, humanity was at a similar level before the foundations of linear algebra were laid. Today, linear algebra is the hidden engine behind modern technology—from autonomous cars to AI, machine learning, and genetic research.
            
            At the heart of it all lies the pioneering work of Al-Khwarizmi from the Islamic Golden Age, whose ideas became the building blocks of this transformative field.
            
            THE BIRTH OF ALGEBRA:
            Al-Khwarizmi did not use modern notational algebra with X's in equations. Instead, he referred to unknowns as "shay" (an Arabic word meaning 'thing'). In his book, Kitab al-Muḥtassar fi Ḥisab al-Jabr wa al-Muqabala (The Compendious Book on Calculation by Completion and Balancing), he provided comprehensive methods for solving linear and quadratic equations.
            
            The two main operations are:
            1. al-Jabr: Removing negative terms by adding equal quantities to both sides
            2. al-Muqabala: Bringing quantities of the same type to the same side
            
            He solved quadratic equations using a geometric approach. These methods laid the groundwork for solving complex equations in the modern world. The term "al-Jabr" eventually came to represent the entire field of modern Algebra.
            
            The significance is evident in that the term "algorithm" was derived from his name (originally "Algorism" from "Al-Khwarizmi"), symbolizing his lasting influence on problem-solving.
            
            CONTRIBUTIONS TO ARITHMETIC:
            Al-Khwarizmi made significant contributions to arithmetic. His work with Hindu-Arabic numerals helped popularize this number system, which simplified calculations. This numeral system (0-9) became the foundation of modern arithmetic, impacting trade, scientific calculations, and computer science.
            
            His ability to bring together mathematical concepts from various cultures (Indian and Greek) reflects the intellectual openness of the Islamic Golden Age, where scholars engaged in exchange of ideas that furthered human understanding.
            
            ASTRONOMY AND OTHER FIELDS:
            Al-Khwarizmi was deeply involved in astronomy and worked at the House of Wisdom (Bayt al-Hikma) in Baghdad, where he contributed to astronomical tables. His works influenced both Eastern and Western scientific traditions.
            
            LESSONS FOR TODAY:
            His achievements show that Islamic principles and scientific knowledge are harmonious and mutually enriching. By encouraging intellectual exploration, fostering interdisciplinary thinking, and valuing practical contributions, the Muslim community can carry forward Al-Khwarizmi's legacy.
            
            His life demonstrates:
            1. The compatibility of faith and reason
            2. The importance of cross-cultural learning
            3. The value of practical problem-solving
            4. The power of systematic thinking
            5. The impact of sharing knowledge openly
            
            Al-Khwarizmi's legacy reminds us that Muslims have historically been at the forefront of human knowledge and innovation, and can be again.
            """);
        
        articleRepository.save(article1);
        articleRepository.save(article2);
        articleRepository.save(article3);
        articleRepository.save(article4);
        
        logger.info("Successfully initialized {} articles", articleRepository.count());
    }
}
