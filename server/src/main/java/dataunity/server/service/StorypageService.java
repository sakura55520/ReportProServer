package dataunity.server.service;

import dataunity.core.entity.Storypage;
import dataunity.core.mappers.StorypageMapper;

import java.util.List;

public interface StorypageService extends BaseCRUDService<Storypage, StorypageMapper> {

    List<Storypage> listByStoryboard(String storyboardId);

    boolean deleteByStoryboard(String storyboardId);

}