package suite;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import runners.*;
import stepDefinitions.ExamQuestionsStep;

import static org.junit.runners.Suite.*;

@RunWith(Suite.class)
@SuiteClasses({
        LoginRunner.class,
//        LessonTableRunner.class,
//        CurriculumRunner.class,
//        ElectronicMagazineRunner.class,
//        MaterialsRunner.class,
//        ExamQuestionsRunner.class,
        ExamRunner.class,
//        OnlineClassesRunner.class,
//        ExamScheduleRunner.class,
//        MonthlyResultRunner.class,
//        FinalScoreRunner.class,

})

public class KabinetAzmiuSuite {
}