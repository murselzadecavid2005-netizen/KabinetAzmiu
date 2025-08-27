@Exam
Feature: Exam function
  Scenario Outline: Imtahan movzulari buttonuna klik edirik
    Given Yeni pencere acilir
    When Imtahan cedveli bolmesine daxil oluruq
    Then Vaxti kecmis buttonuna click edirik
    And Novbeti 6 ay buttonuna click edirik
    And Kurslar uzre cesidlemeye click edirik
    And Tarixlere gore cesidlemeye click edirik
    And "<axtaris>" buttonuna click edirik
    And Butun kurslar buttonuna click edirik
    And Analoq ve reqem emali buttonuna click ederik
    And Menim kurslarim bolmesine click edirik
    And Hamisi bolmesine daxil oluruq
    And Davam eden buttonuna click edirik
    And Sonra "<axtaris2>" buttonuna click edirik
    And SortBy yazisina click edirik
    And LastAccessed butonuna click edirik
    And Kart buttonuna click edirik
    And Summary bolmesine click edirik

    Examples:
      | axtaris                                 | axtaris2                          |
      | Proqramlaşdırılan Məntiqi Kontrollerlər | İntellektual idarəetmə sistemləri |





